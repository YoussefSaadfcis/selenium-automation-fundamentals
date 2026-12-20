package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class assertion {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        driver = new ChromeDriver();
        driver.navigate().to("https://sauce-demo.myshopify.com/account/login");
    }

    @Test
    public void hardtestAssertion() {

//        SoftAssert assert = new SoftAssert();
        driver.findElement(By.id("customer_email")).sendKeys("saad@gmail.com");
        driver.findElement(By.id("customer_password")).sendKeys("saadsaad");
        driver.findElement(By.cssSelector(".action_bottom >input[value = 'Sign In']")).click();

        Assert.assertTrue(driver.findElement(By.cssSelector(".errors li")).isDisplayed(),
                "Error message is not displayed");


    }

    @Test
    public void testAssertion() {

        SoftAssert softassert = new SoftAssert();
        driver.findElement(By.id("customer_email")).sendKeys("saad@gmail.com");
        driver.findElement(By.id("customer_password")).sendKeys("saadsaad");
        driver.findElement(By.cssSelector(".action_bottom >input[value = 'Sign In']")).click();

        softassert.assertTrue(driver.findElement(By.cssSelector(".errors li")).isDisplayed(),
                "Error message is not displayed");
        softassert.assertTrue(driver.findElement(By.cssSelector(".errors li")).isDisplayed(),
                "Error message is not displayed");
        softassert.assertAll();


    }

    @AfterMethod
    public void teardown() {

    }
}
