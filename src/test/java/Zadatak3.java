
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Zadatak3 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();


        driver.navigate().to("https://www.bing.com");

        Thread.sleep(3000);


        WebElement searchBoxBing = driver.findElement(By.id("sb_form_q"));

        searchBoxBing.sendKeys("Wikipedia");
        searchBoxBing.sendKeys(Keys.ENTER);

        Thread.sleep(3000);


        WebElement wikipediaLink = driver.findElement(By.linkText("Wikipedia"));
        wikipediaLink.click();

        Thread.sleep(3000);

        WebElement searchWikipedia = driver.findElement(By.id("searchInput"));

        searchWikipedia.sendKeys("Nikola Tesla");
        searchWikipedia.sendKeys(Keys.ENTER);

    }
}
