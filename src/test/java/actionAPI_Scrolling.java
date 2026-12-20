import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class actionAPI_Scrolling {


    @Test
    public void rightClickTest() {
        WebDriver driver;
        driver = new ChromeDriver();
        driver.navigate().to("http://localhost:8000/index.html");
        driver.findElement(By.id("tab-btn-advanced")).click();
        Actions action = new Actions(driver);
        action.scrollToElement(driver.findElement(By.id("scroll-container"))).perform();
    }

}


//tab-btn-advanced
