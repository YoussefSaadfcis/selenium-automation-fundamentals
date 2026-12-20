import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class actionAPI_Mouse {
    @Test
    public void rightClickTest() {
        WebDriver driver;
        driver = new ChromeDriver();
        driver.navigate().to("http://localhost:8000/index.html");
        By rightClickButton = By.id("right-click-btn");
        Actions action = new Actions(driver);
        action.contextClick(driver.findElement(rightClickButton)).perform();
    }

    @Test
    public void Hover() {
        WebDriver driver;
        driver = new ChromeDriver();
        driver.navigate().to("https://the-internet.herokuapp.com/hovers");
        By photo = By.cssSelector("[alt = 'User Avatar']");
        Actions action = new Actions(driver);
        action.moveToElement(driver.findElement(photo)).perform();


    }

    @Test
    public void dradAndDrop() {
        WebDriver driver;
        driver = new ChromeDriver();
        driver.navigate().to("http://localhost:8000/index.html");
        By advancedTap = By.id("tab-btn-advanced");
        driver.findElement(advancedTap).click();
        By drag = By.id("drag-source");
        By drop = By.id("drop-target");
        Actions action = new Actions(driver);
        action.dragAndDrop(driver.findElement(drag), driver.findElement(drop)).perform();


    }

    @Test
    public void clickAndHold() {
        WebDriver driver;
        driver = new ChromeDriver();
        driver.navigate().to("http://localhost:8000/index.html");
        By advancedTap = By.id("tab-btn-advanced");
        driver.findElement(advancedTap).click();
        By drag = By.id("drag-source");
        By drop = By.id("drop-target");
        Actions action = new Actions(driver);
        action.clickAndHold(driver.findElement(drag))
                .moveToElement(driver.findElement(drop))
                .release()
                .perform();


    }
}

