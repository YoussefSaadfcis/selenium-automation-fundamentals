import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class BrowserOptions {

    @Test
    public void testBrowserOptions() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless");
        options.setAcceptInsecureCerts(true);

        WebDriver driver = new ChromeDriver(options);
        driver.navigate().to("https://www.google.com/");
    }
}
