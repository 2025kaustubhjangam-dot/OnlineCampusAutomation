import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class OnlineCampusTest {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeClass
    public void setup() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.get("http://localhost:5173/login");

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
    }

    // ✅ TC1 - Verify Page Loads
    @Test(priority = 1)
    public void verifyPageLoads() {
        WebElement heading = driver.findElement(By.tagName("h1"));
        Assert.assertEquals(heading.getText(), "Login");
    }

    // ✅ TC2 - Verify User Can Enter Credentials
    @Test(priority = 2)
    public void verifyInputFields() {

        WebElement email = driver.findElement(By.cssSelector("input[placeholder='Email']"));
        WebElement password = driver.findElement(By.cssSelector("input[placeholder='Password']"));

        email.sendKeys("test@gmail.com");
        password.sendKeys("123456");

        Assert.assertEquals(email.getAttribute("value"), "test@gmail.com");
        Assert.assertEquals(password.getAttribute("value"), "123456");
    }

    // ✅ TC3 - Verify Login Submission Alert
    @Test(priority = 3)
    public void verifyLoginSubmission() {

        WebElement button = driver.findElement(By.xpath("//button[text()='Login']"));
        button.click();

        wait.until(ExpectedConditions.alertIsPresent());

        String alertText = driver.switchTo().alert().getText();
        Assert.assertEquals(alertText, "Login Submitted");

        driver.switchTo().alert().accept();
    }

    // ✅ TC4 - Verify Button Exists
    @Test(priority = 4)
    public void verifyButtonExists() {
        WebElement button = driver.findElement(By.xpath("//button[text()='Login']"));
        Assert.assertTrue(button.isDisplayed());
    }

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}