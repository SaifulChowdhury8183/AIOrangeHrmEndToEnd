package AiTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class saucelab {
    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    @Test
    public void testOrangeHRMLoginLogout() {
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

        // Wait for username field
        WebElement usernameField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        Assert.assertTrue(usernameField.isDisplayed(), "Username field is not visible");
        System.out.println("Username field visible: " + usernameField.isDisplayed());

        // Wait for password field
        WebElement passwordField = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.name("password")));
        Assert.assertTrue(passwordField.isDisplayed(), "Password field is not visible");
        System.out.println("Password field visible: " + passwordField.isDisplayed());

        // Wait for login button
        WebElement loginButton = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("button[type='submit']")));
        Assert.assertTrue(loginButton.isDisplayed(), "Login button is not visible");
        System.out.println("Login button visible: " + loginButton.isDisplayed());

        // Check logo or heading
        WebElement logo = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".orangehrm-login-branding img, .orangehrm-login-title")));
        Assert.assertTrue(logo.isDisplayed(), "Logo or heading is not visible");
        System.out.println("Logo or heading visible: " + logo.isDisplayed());

        // Enter credentials and login
        usernameField.sendKeys("Admin");
        passwordField.sendKeys("admin123");
        loginButton.click();

        // Wait for logout button (user dropdown and logout link)
        WebElement userDropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".oxd-userdropdown-tab")));
        userDropdown.click();
        WebElement logoutLink = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[text()='Logout']")));
        Assert.assertTrue(logoutLink.isDisplayed(), "Logout link is not visible");
        System.out.println("Logout link visible: " + logoutLink.isDisplayed());

        // Capture and print the title
        String pageTitle = driver.getTitle();
        System.out.println("Page title: " + pageTitle);
        Assert.assertNotNull(pageTitle, "Page title is null");
        Assert.assertFalse(pageTitle.trim().isEmpty(), "Page title is empty");

        // Click logout
        logoutLink.click();

        // Verify login button is visible again
        WebElement loginButtonAfterLogout = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button[type='submit']")));
        Assert.assertTrue(loginButtonAfterLogout.isDisplayed(), "Login button is not visible after logout");
        System.out.println("Login button visible after logout: " + loginButtonAfterLogout.isDisplayed());
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
