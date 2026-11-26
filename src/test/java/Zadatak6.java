import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Zadatak6 {


    @BeforeClass
    public void beforeClass() {
        System.out.println("Dobrodosli na kurs");
    }


    @BeforeMethod
    public void beforeMethod() {
        System.out.println("Ucim za test");
    }


    @Test(priority = 1)
    public void testSQL() {
        System.out.println("SQL");
    }


    @Test(priority = 2)
    public void testJava() {
        System.out.println("Java");
    }


    @Test(priority = 3)
    public void testSelenium() {
        System.out.println("Selenium");
    }


    @AfterMethod
    public void afterMethod() {
        System.out.println("Polozen test");
    }


    @AfterClass
    public void afterClass() {
        System.out.println("Polozen kurs");
    }
}