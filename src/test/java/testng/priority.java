package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class priority {
    WebDriver Driver;

    @BeforeClass
    public void beforeClass() {
        Driver = new ChromeDriver();
        Driver.navigate().to("https://the-internet.herokuapp.com/login");
    }

    @Test(priority = 2)
    public void test1() {
        System.out.println("Test 1");
    }

    @Test(priority = 1)
    public void test2() {
        System.out.println("Test 2");
    }


    @AfterClass
    public void afterClass() {
        Driver.quit();
    }


}
