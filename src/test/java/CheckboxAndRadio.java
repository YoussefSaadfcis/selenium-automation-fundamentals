import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CheckboxAndRadio {

    //find checkbox by id
    @Test
    public void testCheckbox() {
        WebDriver driver;
        driver = new ChromeDriver();
        driver.navigate().to("http://localhost:8000/index.html");
        By checkbox = By.id("cb-selenium");
        driver.findElement(checkbox).click();

    }

    //find checkbox by xpath
    @Test
    public void testCheckboxByXpath() {
        WebDriver driver;
        driver = new ChromeDriver();
        driver.navigate().to("http://localhost:8000/index.html");
        By checkbox = By.cssSelector("input[type='checkbox'][value = 'cypress']");
        driver.findElement(checkbox).click();

    }

    @Test
    public void testTwoCheckboxes() {
        WebDriver driver;
        driver = new ChromeDriver();
        driver.navigate().to("http://localhost:8000/index.html");
        By checkbox2 = By.cssSelector("input[type='checkbox'][value = 'cypress']");
        By checkbox1 = By.id("cb-selenium");
        driver.findElement(checkbox1).click();
        driver.findElement(checkbox2).click();

    }
}
