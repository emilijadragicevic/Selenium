import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Zadatak4a {

    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();


        driver.navigate().to("https://practicetestautomation.com/practice-test-login/");

        Thread.sleep(3000);

        WebElement usernameBox = driver.findElement(By.id("username"));
        usernameBox.clear();
        usernameBox.sendKeys("student");

        WebElement passwordBox = driver.findElement(By.id("password"));
        passwordBox.clear();
        passwordBox.sendKeys("Password123");

        WebElement submitButton = driver.findElement(By.id("submit"));
        submitButton.click();

        Thread.sleep(3000);

        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://practicetestautomation.com/logged-in-successfully/";
        Assert.assertEquals(actualURL, expectedURL);

        WebElement successMessage = driver.findElement(By.tagName("h1"));
        String actualMessage = successMessage.getText();
        String expectedMessage = "Logged In Successfully";
        Assert.assertEquals(actualMessage, expectedMessage);

        WebElement logoutButton = driver.findElement(By.linkText("Log out"));
        Assert.assertTrue(logoutButton.isDisplayed());


        Thread.sleep(3000);


        String actualLoginPageURL = driver.getCurrentUrl();
        String expectedLoginPageURL = "https://practicetestautomation.com/practice-test-login/";
        Assert.assertEquals(actualLoginPageURL, expectedLoginPageURL);


        driver.quit();
    }
}