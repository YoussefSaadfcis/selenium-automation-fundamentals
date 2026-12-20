package testng;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;


public class dependency {

    WebDriver Driver;

    @BeforeClass
    public void beforeClass() {
        Driver = new ChromeDriver();
        Driver.navigate().to("https://the-internet.herokuapp.com/login");
    }

    @Test(dependsOnMethods = {"test2"})
    public void test1() {
        System.out.println("Test 1");
    }

    @Test()
    public void test2() {
        System.out.println("Test 2");
    }

    //enable false will skip the test case <<--------------
    @Test(enabled = false)
    public void test3() {
        System.out.println("Test 3");
    }


    @AfterClass
    public void afterClass() {
        Driver.quit();
    }

}
