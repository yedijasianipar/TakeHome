package ui.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import ui.base.BaseUITest;
import ui.pages.LoginPage;
import ui.pages.GistPage;
import utils.ConfigReader;
import java.util.logging.Logger;

public class GistTest extends BaseUITest {

    private static final Logger logger = Logger.getLogger(GistTest.class.getName());
    // Membuat nama file unik berbasis timestamp agar tidak konflik di sistem GitHub
    private final String testFilename = "TestQA_Automation_" + System.currentTimeMillis() + ".txt";

    @Test(description = "Verify Full Gist CRUD Lifecycle (Login, Create, Edit, Delete, Verify List)")
    public void testGistFullLifecycle() throws InterruptedException {
        // 1. Inisialisasi Page Objects (Aman dari NullPointer karena dijalankan di dalam @Test)
        LoginPage loginPage = new LoginPage();
        GistPage gistPage = new GistPage();

        // 2. Ambil data konfigurasi dari staging.properties
        String username = ConfigReader.getProperty("github.username");
        String password = ConfigReader.getProperty("github.password");

        logger.info("=== Eksekusi Skenario: Full Gist CRUD Lifecycle ===");
        test.info("=== Eksekusi Skenario: Full Gist CRUD Lifecycle ===");

        // ==========================================
        // STEP 1: LOGIN (Di sini kamu masukkan OTP manual jika diminta)
        // ==========================================
        test.info("Langkah 1: Mengisi kredensial dan melakukan login.");
        loginPage.clickSignInHeader();
        loginPage.loginToGitHub(username, password);

        // Validasi login sukses. Jika akunmu kena OTP, naikkan explicit wait di BasePage ke 90 detik
        Assert.assertTrue(gistPage.isUserLoggedIn(), "FAILED: Gagal masuk ke Dashboard Gist!");
        test.pass("Langkah 1 Berhasil: User berhasil login.");

        // ==========================================
        // STEP 2: CREATE GIST
        // ==========================================
        test.info("Langkah 2: Membuat Public Gist baru dengan nama file: " + testFilename);
        gistPage.clickCreateNewGist();
        gistPage.fillGistForm("Automation Test Gist", testFilename, "Hello QA!");
        gistPage.submitPublicGist();

        Assert.assertEquals(gistPage.getGistFilename(), testFilename, "FAILED: Gagal mendeteksi Gist baru yang dibuat!");
        test.pass("Langkah 2 Berhasil: Gist sukses dibuat.");

        // ==========================================
        // STEP 3: EDIT GIST
        // ==========================================
        test.info("Langkah 3: Mengedit isi dokumen Gist.");
        // Kita tidak perlu memanggil driver.navigate().to() karena posisi browser sudah di halaman detail
        gistPage.clickEditGist();
        gistPage.fillGistFormForEdit("Automation Test Gist Update", " // edited code modification");
        gistPage.submitEditGist();

        Assert.assertEquals(gistPage.getGistFilename(), testFilename, "FAILED: Nama file berubah atau proses update gagal!");
        test.pass("Langkah 3 Berhasil: Isi Gist sukses diperbarui.");

        // ==========================================
        // STEP 4: DELETE GIST
        // ==========================================
        test.info("Langkah 4: Menghapus Gist dari sistem.");
        gistPage.clickDeleteGist();
        test.pass("Langkah 4 Berhasil: Gist sukses dihapus.");

        // ==========================================
        // STEP 5: VERIFY DELETED DATA FROM LIST
        // ==========================================
        test.info("Langkah 5: Memverifikasi berkas sudah hilang dari daftar profil user.");

        // Jeda waktu 2 detik agar sistem backend GitHub selesai menyinkronkan penghapusan data
        Thread.sleep(2000);

        driver.navigate().to("https://gist.github.com/" + username);
        Assert.assertTrue(driver.getCurrentUrl().contains(username), "FAILED: Gagal memuat halaman daftar profil!");

        boolean isDeletedGistStillVisible = driver.getPageSource().contains(testFilename);
        Assert.assertFalse(isDeletedGistStillVisible, "FAILED: Bug ditemukan! Gist yang dihapus masih terlihat di list.");

        test.pass("Langkah 5 Berhasil: Skenario E2E Selesai tanpa cela.");
        logger.info("=== Skenario Gist CRUD Lifecycle LULUS PASSED ===");
    }
}