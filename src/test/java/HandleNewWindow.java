import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HandleNewWindow {

    @Test
    public void newWindowTest() {

        WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://the-internet.herokuapp.com/windows");
        driver.findElement(By.cssSelector(".example > a")).click();
        String newTap = driver.getWindowHandles().stream().toList().get(1);
        driver.switchTo().window(newTap);
        System.out.println(driver.findElement(By.tagName("h3")).getText());

    }


}
