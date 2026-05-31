package api.tests;

import api.base.BaseAPITest;
import api.services.UserServices;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.*;
import utils.ExtentReportAPI;
import java.lang.reflect.Method;

import static org.hamcrest.Matchers.*;

public class UserTest extends BaseAPITest {

    private String newUserId;
    private ExtentReports extent;
    private ExtentTest test;

    @BeforeClass
    public void initReport() {
        extent = ExtentReportAPI.getInstance();
    }

    @BeforeMethod
    public void setupTest(Method method) {
        // Mengambil deskripsi dari anotasi @Test
        Test testAnnotation = method.getAnnotation(Test.class);
        test = extent.createTest(method.getName(), testAnnotation.description());
    }

    @AfterClass
    public void finalizeReport() {
        extent.flush();
    }

    @Test(description = "Verify system can fetch user list by specific page", priority = 1)
    public void verifyFetchingUserList() {
        try {
            int targetPage = 2;
            test.info("Fetching user list for page: " + targetPage);

            Response response = UserServices.fetchUserList(baseRequestSpec, targetPage);

            response.then().assertThat()
                    .statusCode(200)
                    .body("page", is(targetPage))
                    .body("data", notNullValue());

            test.pass("Successfully fetched user list for page " + targetPage);
        } catch (AssertionError | Exception e) {
            test.fail(e);
            throw e;
        }
    }

    @Test(description = "Verify system can retrieve single user details by ID", priority = 2)
    public void verifyRetrievingSingleUser() {
        try {
            int activeUserId = 2;
            test.info("Retrieving details for user ID: " + activeUserId);

            Response response = UserServices.fetchUserById(baseRequestSpec, activeUserId);

            Assert.assertEquals(response.statusCode(), 200, "[Error] Status code tidak sesuai!");
            response.then().assertThat().body("data.id", equalTo(activeUserId));

            test.pass("Successfully retrieved user details for ID: " + activeUserId);
        } catch (AssertionError | Exception e) {
            test.fail(e);
            throw e;
        }
    }

    @Test(description = "Verify system can register/create a new user record", priority = 3)
    public void verifyUserCreation() {
        try {
            String registrationPayload = "{\"name\": \"Dija Sianipar\", \"job\": \"QA Automation Engineer\"}";
            test.info("Creating new user with payload: " + registrationPayload);

            Response response = UserServices.createNewUser(baseRequestSpec, registrationPayload);

            Assert.assertEquals(response.statusCode(), 201, "[Error] Gagal membuat user baru!");
            newUserId = response.jsonPath().getString("id");

            response.then().assertThat()
                    .body("name", equalTo("Dija Sianipar"))
                    .body("job", equalTo("QA Automation Engineer"));

            test.pass("Successfully created user with ID: " + newUserId);
        } catch (AssertionError | Exception e) {
            test.fail(e);
            throw e;
        }
    }

    @Test(description = "Verify system can update existing user information", priority = 4, dependsOnMethods = "verifyUserCreation")
    public void verifyUserInformationUpdate() {
        try {
            String updatePayload = "{\"name\": \"Dija Sianipar\", \"job\": \"Senior QA Automation\"}";
            test.info("Updating user ID: " + newUserId + " with payload: " + updatePayload);

            int targetId = Integer.parseInt(newUserId);
            Response response = UserServices.updateUserRecord(baseRequestSpec, targetId, updatePayload);

            response.then().assertThat()
                    .statusCode(200)
                    .body("job", equalTo("Senior QA Automation"))
                    .body("updatedAt", notNullValue());

            test.pass("Successfully updated user information for ID: " + targetId);
        } catch (AssertionError | Exception e) {
            test.fail(e);
            throw e;
        }
    }

    @Test(description = "Verify system can remove a user record cleanly", priority = 5, dependsOnMethods = "verifyUserInformationUpdate")
    public void verifyUserDeletion() {
        try {
            test.info("Deleting user ID: " + newUserId);
            int targetId = Integer.parseInt(newUserId);

            Response response = UserServices.removeUserRecord(baseRequestSpec, targetId);

            response.then().assertThat().statusCode(204);
            test.pass("Successfully deleted user with ID: " + targetId);
        } catch (AssertionError | Exception e) {
            test.fail(e);
            throw e;
        }
    }
}