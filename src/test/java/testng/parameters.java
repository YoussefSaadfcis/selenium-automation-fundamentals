package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parameters {

    WebDriver Driver;

    @BeforeClass
    public void beforeClass() {
        Driver = new ChromeDriver();
        Driver.navigate().to("https://the-internet.herokuapp.com/login");
    }

    @Parameters({"username", "password"})
    @Test
    public void validLogin(String username, String password) {
        Driver.findElement(By.id("username")).sendKeys(username);
        Driver.findElement(By.id("password")).sendKeys(password);
        Driver.findElement(By.cssSelector("button[type='submit']")).click();
        Assert.assertTrue(Driver.findElement(By.cssSelector(".flash.success")).isDisplayed(), "Login failed");
    }

    @AfterClass
    public void afterClass() {
        Driver.quit();
    }
}
