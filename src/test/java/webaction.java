import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.pagefactory.ByAll;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class webaction {
    WebDriver driver;

    By formElement = new ByAll(By.id("username"), By.cssSelector("input[placeholder='Enter password...']"),
            By.xpath("//*[@id=\"search-input\"]"),
            By.xpath("//*[@id=\"search-input\"]"),
            By.cssSelector("div[class *='bg-white']  textarea[placeholder *='Write']"));

    By userName = By.id("username");
    By password = By.cssSelector("input[placeholder='Enter password...']");
    By search = By.xpath("//*[@id=\"search-input\"]");
    By textarea = By.cssSelector("div[class *='bg-white']  textarea[placeholder *='Write']");


    By singleClickButton = By.id("single-click-btn");
    By doubleClickButton = By.id("double-click-btn");
    By result = By.id("btn-click-result");

    // @Test
//    public void testcase1() {
//        driver = new ChromeDriver();
//        navigate("http://localhost:8000/index.html");
//        findElement(singleClickButton).click();
//
//        String resultText = findElement(result).getText();
//        System.out.println("Result after single click: " + resultText);
//
//        findElement(doubleClickButton).click();
//        findElement(doubleClickButton).click();
//
//        resultText = findElement(result).getText();
//        System.out.println("Result after double click: " + resultText);
//
//
//    }

    // using id and cssSelector and xpath to locate elements and perform actions on them
//    @Test
//    public void testcase2() {
//        driver = new ChromeDriver();
//        navigate("http://localhost:8000/index.html");
//        findElement(userName).sendKeys("testuser");
//        findElement(password).sendKeys("testpassword");
//        findElement(search).sendKeys("test search");
//        findElement(textarea).sendKeys("This is a test message.");
//
//
//    }

    //@Test
//    public void testcase3() {
//        driver = new ChromeDriver();
//        navigate("http://localhost:8000/index.html");
//        driver.findElements(formElement).get(0).sendKeys("testuser");
//        driver.findElements(formElement).get(1).sendKeys("testpassword");
//        driver.findElements(formElement).get(2).sendKeys("test search");
//        driver.findElements(formElement).get(3).sendKeys("This is a test message.");
//
//
//    }

//    @Test
//    public void testcase4() {
//        driver = new ChromeDriver();
//        navigate("https://aa-practice-test-automation.vercel.app/index.html");
//        // Narrow down to a <label> tag specifically
//        By passwordLabel = RelativeLocator.with(By.tagName("label"))
//                .above(By.id("inputPassword"));
//
//        WebElement labelElement = findElement(passwordLabel);
//        System.out.println("Password label text: " + labelElement.getText());
//    }

//    @Test
//    public void testcase5() {
//        driver = new ChromeDriver();
//        navigate("https://aa-practice-test-automation.vercel.app/index.html");
//        // Narrow down to a <label> tag specifically
//        By checkbox = RelativeLocator.with(By.cssSelector("div[class *='form-check']  input[class *='form-check-input']")).toLeftOf(By.cssSelector("label[for='rememberMe']"));
//
//        WebElement labelElement = findElement(checkbox);
//        labelElement.click();
//    }

    // upload file using  System.getProperty("user.dir")
    @Test
    public void testcase6() {
        driver = new ChromeDriver();
        navigate("http://localhost:8000/index.html");
        By file = By.id("file-upload");
        String filepath = System.getProperty("user.dir") + "\\src\\testfile";
        findElement(file).sendKeys(filepath);

    }

    // check if the element displayed or not using isDisplayed() method
//    @Test
//    public void testcase7() {
//        driver = new ChromeDriver();
//        navigate("http://localhost:8000/index.html");
//        if (findElement(password).isDisplayed()) {
//            System.out.println("Password field is displayed");
//        } else {
//            System.out.println("Password field is not displayed");
//        }
//    }


    //    //shadow dom testcase
//    @Test
//    public void testcase8() {
//        driver = new ChromeDriver();
//        navigate("http://watir.com/examples/shadow_dom.html");
//        By shadowHost = By.id("shadow_host");
//        WebElement shadowHostElement = findElement(shadowHost);
//        shadowHostElement.getShadowRoot().findElement(By.cssSelector("[type = text]")).sendKeys("test shadow dom");
//
//    }


    // testcase to wait for an element to be visible using explicit wait
    @Test
    public void testcase9() {

        driver = new ChromeDriver();
        navigate("https://the-internet.herokuapp.com/dynamic_loading/2");

        By displayedText = By.cssSelector("#finish >h4");
        By but = By.tagName("button");
        findElement(but).click();
        new WebDriverWait(driver, Duration.ofSeconds(30))
                .until(ExpectedConditions.visibilityOfElementLocated(displayedText));
        System.out.println(findElement(displayedText).getText());

    }

    public void navigate(String url) {
        driver.navigate().to(url);
    }

    public WebElement findElement(By locator) {
        return driver.findElement(locator);
    }


    //test using implicit wait
    @Test
    public void imlicitWaitTest() {
        By startButton = By.cssSelector("#start>button");
        By msg = By.cssSelector("#finish>h4");
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");
        driver.findElement(startButton).click();
        String text = driver.findElement(msg).getText();
        System.out.println(text);
        //Implement implicit wait test logic here
    }
}
