import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Domaci1 {
    public static void main(String[] args) throws InterruptedException {


        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.navigate().to("https://www.youtube.com");

        Thread.sleep(3000);

        WebElement searchBox = driver.findElement(By.name("search_query"));
        searchBox.sendKeys("Sultans of swing");

        searchBox.sendKeys(Keys.ENTER);

        Thread.sleep(5000);

        ArrayList<WebElement> listaPesama = new ArrayList<>(driver.findElements(By.xpath("//a[@id='video-title']")));

        listaPesama.get(0).click();

        Thread.sleep(266000);
        driver.quit();


    }
}


