import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Zadatak5 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.navigate().to("https://wordpress.com/");

        WebElement logInButton = driver.findElement(By.linkText("Log in"));
        wait.until(ExpectedConditions.elementToBeClickable(logInButton));
        logInButton.click();


        WebElement usernameBox = driver.findElement(By.id("usernameOrEmail"));
        wait.until(ExpectedConditions.visibilityOf(usernameBox));
        usernameBox.clear();
        usernameBox.sendKeys("emilijadragicevic1234@gmail.com");

        Thread.sleep(10000);

        WebElement continueButton = driver.findElement(By.cssSelector("button[type='submit']"));
        wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        continueButton.click();


        WebElement passwordBox = driver.findElement(By.id("password"));
        wait.until(ExpectedConditions.visibilityOf(passwordBox));
        passwordBox.clear();
        passwordBox.sendKeys("itbootcamp123");


        WebElement submitButton = driver.findElement(By.cssSelector("button[type='submit']"));
        wait.until(ExpectedConditions.elementToBeClickable(submitButton));
        submitButton.click();


        WebElement profileMenu = driver.findElement(By.className("omnibar__user-menu"));
        Assert.assertTrue(profileMenu.isDisplayed());

        wait.until(ExpectedConditions.urlToBe("https://wordpress.com/reader"));
        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://wordpress.com/reader";
        Assert.assertEquals(actualURL, expectedURL);

        driver.quit();

    }
}
