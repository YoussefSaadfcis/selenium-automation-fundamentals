import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class droplist {

    // Test method to select an option from a dropdown list (tag is select)
    @Test
    public void testDroplist() {
        WebDriver driver;
        driver = new ChromeDriver();
        driver.navigate().to("http://localhost:8000/index.html");
        Select select = new Select(driver.findElement(By.id("country-select")));
        select.selectByIndex(1);
    }

    // Test method to select an option from a dropdown list (tag is't select)
    @Test
    public void testDroplistWithoutTag() {
        WebDriver driver;
        driver = new ChromeDriver();
        driver.navigate().to("http://localhost:8000/index.html");
        driver.findElement(By.id("country-select")).click();
        driver.findElement(By.xpath("//option[@value='CA']")).click();
    }
}
