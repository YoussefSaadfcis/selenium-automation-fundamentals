import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Dyanmic_Locators {
    WebDriver driver = new ChromeDriver();

    @Test
    public void testDynamicLocators() {

        driver.navigate().to("https://jquery.com/");
        new Actions(driver).moveToElement(driver.findElement(By.cssSelector(".links a[href=\"https://openjsf.org/\"]"))).perform();
        DL("Join");
    }

    public void DL(String locator) {
        driver.findElement(By.xpath("//a['" + locator + "']")).click();


    }
}
