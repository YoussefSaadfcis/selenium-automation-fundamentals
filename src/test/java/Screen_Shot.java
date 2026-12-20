import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class Screen_Shot {

    @Test
    public void ScreenShot() throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");
        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File DestFile = new File("src/test/Alerts.png");
        FileUtils.copyFile(srcFile, DestFile);

    }

    @Test
    public void ScreenShotForElement() throws IOException {
        WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://the-internet.herokuapp.com/javascript_alerts");
        File srcFile = driver.findElement(By.cssSelector("button[onclick='jsAlert()']")).getScreenshotAs(OutputType.FILE);
        File DestFile = new File("src/test/AlertAsElment.png");
        FileUtils.copyFile(srcFile, DestFile);

    }
}
//driver.find_element(By.CSS_SELECTOR, "button[onclick='jsAlert()']")