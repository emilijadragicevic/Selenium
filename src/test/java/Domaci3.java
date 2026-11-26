import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;

public class Domaci3 {
    public static void main(String[] args) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");


        WebElement startButton = driver.findElement(By.cssSelector("#start button"));
        startButton.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        WebElement helloWorldText = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));


        String actualText = helloWorldText.getText();
        String expectedText = "Hello World!";

        Assert.assertEquals(actualText, expectedText);
        System.out.println("Pruka koja je prikazana: " + actualText);

        driver.quit();
    }
}