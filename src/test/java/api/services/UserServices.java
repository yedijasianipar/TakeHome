package api.services;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import static io.restassured.RestAssured.given;

public class UserServices {
    // Mengubah nama konstanta basis agar lebih simpel
    private static final String BASE_PATH = "/users";

    // 1. GET List
    public static Response fetchUserList(RequestSpecification requestSpec, int pageNumber) {
        return given()
                .spec(requestSpec)
                .queryParam("page", pageNumber)
                .when()
                .get(BASE_PATH);
    }

    // 2. GET by ID
    public static Response fetchUserById(RequestSpecification requestSpec, int userId) {
        return given()
                .spec(requestSpec)
                .pathParam("userId", userId)
                .when()
                .get(BASE_PATH + "/{userId}"); // Menghilangkan konstanta kedua, diganti konkatenasi string
    }

    // 3. CREATE
    public static Response createNewUser(RequestSpecification requestSpec, String jsonBody) {
        return given()
                .spec(requestSpec)
                .body(jsonBody)
                .when()
                .post(BASE_PATH);
    }

    // 4. UPDATE
    public static Response updateUserRecord(RequestSpecification requestSpec, int userId, String jsonBody) {
        return given()
                .spec(requestSpec)
                .pathParam("userId", userId)
                .body(jsonBody)
                .when()
                .put(BASE_PATH + "/{userId}");
    }

    // 5. DELETE
    public static Response removeUserRecord(RequestSpecification requestSpec, int userId) {
        return given()
                .spec(requestSpec)
                .pathParam("userId", userId)
                .when()
                .delete(BASE_PATH + "/{userId}");
    }
}