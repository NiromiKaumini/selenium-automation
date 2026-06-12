// LoginTests.java (Test Class)
package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;

public class LoginTests {
    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeClass
    public void setupClass() {
        WebDriverManager.chromedriver().setup();
    }

    @BeforeMethod
    public void setupTest() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        driver = new ChromeDriver(options);
        driver.get("https://demo.phppointofsale.com/index.php/login");
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1)
    public void successfulLoginWithValidCredentials() {
        loginPage.login("admin", "pointofsale");
        Assert.assertTrue(driver.getCurrentUrl().contains("home"),
                "Successful login should redirect to home page");
    }

    @Test(priority = 2)
    public void errorMessageDisplayedForInvalidPassword() {
        loginPage.login("admin", "wrong_password");
        Assert.assertTrue(loginPage.getErrorMessage().toLowerCase().contains("invalid"),
                "Error message should appear for invalid credentials");
    }

    @Test(priority = 3)
    public void emptyCredentialsValidation() {
        loginPage.login("", "");
        Assert.assertTrue(loginPage.getErrorMessage().toLowerCase().contains("required"),
                "Validation messages should appear for empty fields");
    }

    @Test(priority = 4)
    public void passwordFieldMaskingVerification() {
        Assert.assertTrue(loginPage.isPasswordMasked(),
                "Password input should be masked with asterisks/bullets");
    }

    @Test(priority = 5)
    public void sessionExpirationAfterInactivity() throws InterruptedException {
        loginPage.login("admin", "pointofsale");
        Thread.sleep(120000); // Wait for session timeout (adjust based on actual timeout)
        driver.navigate().refresh();
        Assert.assertTrue(loginPage.isOnLoginPage(),
                "Should redirect to login page after session timeout");
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
