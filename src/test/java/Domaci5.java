import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.time.Duration;

public class Domaci5 {

    WebDriver driver;

    @BeforeClass
    public void setUp() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.navigate().to("https://demoqa.com/text-box");
        Thread.sleep(2000);
    }

    @Test
    public void userCanSubmitTextBoxForm() throws InterruptedException {
        WebElement fullNameField = driver.findElement(By.id("userName"));
        WebElement emailField = driver.findElement(By.id("userEmail"));
        WebElement currentAddressField = driver.findElement(By.id("currentAddress"));
        WebElement permanentAddressField = driver.findElement(By.id("permanentAddress"));
        WebElement submitButton = driver.findElement(By.id("submit"));

        String fullName = "Emilija Dragićević";
        String email = "emiliemma987@gmail.com";
        String currentAddress = "Vidovdanska 121";
        String permanentAddress = "Vidovdanska 121";

        fullNameField.clear();
        fullNameField.sendKeys(fullName);
        Thread.sleep(1500);

        emailField.clear();
        emailField.sendKeys(email);
        Thread.sleep(1500);

        currentAddressField.clear();
        currentAddressField.sendKeys(currentAddress);
        Thread.sleep(1500);

        permanentAddressField.clear();
        permanentAddressField.sendKeys(permanentAddress);
        Thread.sleep(1500);

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);
        Thread.sleep(1000);
        submitButton.click();
        Thread.sleep(2000);

        WebElement output = driver.findElement(By.id("output"));
        Assert.assertTrue(output.isDisplayed());
        Assert.assertTrue(output.getText().contains(fullName));
        Assert.assertTrue(output.getText().contains(email));
        Assert.assertTrue(output.getText().contains(currentAddress));
        Assert.assertTrue(output.getText().contains(permanentAddress));
    }

    @AfterClass
    public void tearDown() throws InterruptedException {
        Thread.sleep(3000);
        driver.quit();
    }
}

