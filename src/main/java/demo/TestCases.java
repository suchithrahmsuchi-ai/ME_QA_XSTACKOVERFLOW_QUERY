package demo;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {

    ChromeDriver driver;
    WebDriverWait wait;

 
    public TestCases() {

        WebDriverManager.chromedriver().timeout(30).setup();
        driver = createDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }

    private ChromeDriver createDriver() {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-infobars");
        options.addArguments("--start-maximized");
        options.addArguments("--disable-extensions");
        options.addArguments("--disable-notifications");
        options.addArguments("--remote-allow-origins=*");

        LoggingPreferences logs = new LoggingPreferences();
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        System.setProperty(
                ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY,
                "chromedriver.log");

        ChromeDriver newDriver = new ChromeDriver(options);
        newDriver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

        return newDriver;
    }

    private void ensureDriver() {
        try {
            driver.getTitle();
        } catch (Exception e) {
            driver = createDriver();
        }
    }

    public void endTest() {
        if (driver != null) {
            driver.quit();
        }
    }


    public void testCase01() {

        ensureDriver();
        System.out.println("Start TestCase01");
        driver.get("https://stackoverflow.com/");
        wait.until(ExpectedConditions.urlContains("stackoverflow")); 
        String url = driver.getCurrentUrl();
        if (url.contains("stackoverflow")) {
            System.out.println("PASS: URL contains 'stackoverflow'");
        } else {
            System.out.println("FAIL: URL verification failed");
        }
        System.out.println("End TestCase01");
    }


public void testCase02() throws InterruptedException {

    ensureDriver();
    System.out.println("Start TestCase02");

    driver.get("https://stackoverflow.com/");

    WebElement searchBox = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.name("q")));

    searchBox.clear();
    searchBox.sendKeys("Python list comprehension");
    searchBox.submit();

   
    Thread.sleep(3000);

    String currentUrl = driver.getCurrentUrl();

    if (!currentUrl.equals("https://stackoverflow.com/")) {
        System.out.println("PASS: Search action performed");
    } else {
        System.out.println("FAIL: Search action failed");
    }

    System.out.println("End TestCase02");
}

public void testCase03() throws InterruptedException {

    ensureDriver();
    System.out.println("Start TestCase03");

    driver.get("https://stackoverflow.com/tags");

    try {
        WebElement cookieBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//button[contains(text(),'Necessary cookies only')]")));
        cookieBtn.click();
    } catch (Exception e) {
        
    }
    WebElement tagSearch = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("tagfilter")));
    tagSearch.clear();
    tagSearch.sendKeys("javascript");
   
    wait.until(ExpectedConditions.presenceOfElementLocated(
            By.id("tags-browser")));

    Thread.sleep(2000); 
    WebElement jsTag = driver.findElement(
            By.xpath("//div[@id='tags-browser']//a[text()='javascript']"));         
    if (jsTag.getText().equals("javascript")) {
        jsTag.click();
        System.out.println("Clicked javascript tag");
    } else {
        System.out.println("FAIL: javascript tag not found");
        return;
    }
    wait.until(ExpectedConditions.urlContains("tagged/javascript"));
    System.out.println("PASS: Successfully searched and selected javascript tag");
    System.out.println("End TestCase03");
}

   public void testCase04() {
    ensureDriver();
    System.out.println("Start TestCase04");
    driver.get("https://stackoverflow.com/questions");
    WebElement scoreButton = wait.until(
            ExpectedConditions.elementToBeClickable(
                    By.xpath("//a[contains(text(),'Score')]")));
    scoreButton.click();
    wait.until(ExpectedConditions.urlContains("tab=Votes"));
    System.out.println("PASS: Clicked on Score and sorted successfully");
    System.out.println("End TestCase04");
}
}