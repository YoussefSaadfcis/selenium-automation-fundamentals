package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ThreadGuard;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parallel_execution_testng {

    // Using ThreadLocal to ensure thread safety when running tests in parallel
    ThreadLocal<WebDriver> driverThreadLocal = new ThreadLocal<>();

    WebDriver Driver;


    @BeforeClass
    public void beforeClass() {

        // Initialize the WebDriver instance for each thread using ThreadGuard to ensure thread safety
        Driver = ThreadGuard.protect(new ChromeDriver());
        driverThreadLocal.set(Driver);
        driverThreadLocal.get().navigate().to("https://the-internet.herokuapp.com/login");
    }

    @Parameters({"username", "password"})
    @Test
    public void validLogin(String username, String password) {
        driverThreadLocal.get().findElement(By.id("username")).sendKeys(username);
        driverThreadLocal.get().findElement(By.id("password")).sendKeys(password);
        driverThreadLocal.get().findElement(By.cssSelector("button[type='submit']")).click();
        Assert.assertTrue(driverThreadLocal.get().findElement(By.cssSelector(".flash.success")).isDisplayed(), "Login success");
    }

    @Parameters({"username", "password"})
    @Test
    public void inValidLogin(String username, String password) {
        driverThreadLocal.get().findElement(By.id("username")).sendKeys(username);
        driverThreadLocal.get().findElement(By.id("password")).sendKeys(password);
        driverThreadLocal.get().findElement(By.cssSelector("button[type='submit']")).click();
        Assert.assertTrue(driverThreadLocal.get().findElement(By.cssSelector(".flash.error")).isDisplayed(), "Login failed");
    }

    @AfterClass
    public void afterClass() {
        driverThreadLocal.get().quit();
        driverThreadLocal.remove();
    }
}
