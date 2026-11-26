import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class Domaci2 {
    public static void main(String[] args) throws InterruptedException {


        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();


        driver.navigate().to("https://the-internet.herokuapp.com/login");

        Thread.sleep(3000);


        WebElement usernameBox = driver.findElement(By.id("username"));
        usernameBox.clear();
        usernameBox.sendKeys("tomsmith");

        WebElement passwordBox = driver.findElement(By.id("password"));
        passwordBox.clear();
        passwordBox.sendKeys("SuperSecretPassword!");


        WebElement loginButton = driver.findElement(By.cssSelector("button[type='submit']"));
        loginButton.click();

        Thread.sleep(3000);


        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://the-internet.herokuapp.com/secure";
        Assert.assertEquals(actualURL, expectedURL);


        WebElement flashMessage = driver.findElement(By.id("flash"));
        Assert.assertTrue(flashMessage.isDisplayed());

        String actualMessage = flashMessage.getText();
        Assert.assertTrue(actualMessage.contains("You logged into a secure area!"));

        System.out.println("Dobijena poruka je: " + actualMessage);

        driver.quit();
    }
}