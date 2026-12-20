import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class actionAPI_keys {

    @Test
    public void rightClickTest() {
        WebDriver driver;
        driver = new ChromeDriver();
        driver.navigate().to("http://localhost:8000/index.html");
        new Actions(driver)
                .keyDown(Keys.SHIFT)
                .sendKeys(driver.findElement(By.id("username")), "a")
                .keyUp(Keys.SHIFT)
                .sendKeys(driver.findElement(By.id("username")), "aa")
                .perform();

        ((RemoteWebDriver) driver).resetInputState();
    }
}
