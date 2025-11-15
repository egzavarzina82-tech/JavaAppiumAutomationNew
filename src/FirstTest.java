import io.appium.java_client.AppiumDriver;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.touch.WaitOptions;
import io.appium.java_client.touch.offset.PointOption;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URL;
import java.time.Duration;
import java.util.Arrays;

public class FirstTest {
    private AppiumDriver driver;

    @Before
    public void setUp() throws Exception {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        capabilities.setCapability("platformName", "Android");
        capabilities.setCapability("appium:deviceName", "And80");
        capabilities.setCapability("appium:platformVersion", "8.0");
        capabilities.setCapability("appium:automationName", "UiAutomator2");
        capabilities.setCapability("appium:appPackage", "org.wikipedia");
        capabilities.setCapability("appium:appActivity", ".main.MainActivity");
        capabilities.setCapability("appium:noReset", "true");

        driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), capabilities);


    }

    @After
    public void tearDown() {
        driver.quit();
    }



    @Test
    public void testArticleTitleAssert() {


            waitForElementAndClick(
                    By.id("org.wikipedia:id/search_container"),
                    "Cannot find search input",
                    5
            );


            waitForElementAndSendKeys(
                    By.id("org.wikipedia:id/search_src_text"),
                    "Metallica discography",
                    "Cannot find search input line",
                    5
            );


            waitForElementAndClick(
                    By.xpath("//*[@resource-id='org.wikipedia:id/page_list_item_title' and @text='Metallica discography']"),
                    "Cannot find 'Metallica discography' search result",
                    10
            );


            waitForElementAndClick(
                    By.xpath("//android.view.View[@content-desc='Metallica discography']"),
                    "Cannot find title 'Metallica discography'",
                    10
            );

            // Проверяем, что есть title
            assertElementPresent(
                    By.xpath("//android.view.View[@content-desc='Metallica discography']"),
                    "Article title is missing!");
        }


        private WebElement waitForElementPresent(By by, String error_message, long timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, timeoutSeconds);
        wait.withMessage(error_message + "\n");
        return
                wait.until( ExpectedConditions.presenceOfElementLocated(by));
    }


    private WebElement waitForElementAndClick(By by, String error_message, long timeoutInSeconds) {
        WebElement element = waitForElementPresent(by, error_message, timeoutInSeconds);
        element.click();
        return element;
    }


    private WebElement waitForElementAndSendKeys(By by, String value, String error_message, long timeoutInSeconds) {
        WebElement element = waitForElementPresent(by, error_message, timeoutInSeconds);
        element.sendKeys(value);
        return element;
    }


        protected void assertElementPresent(By xpath, String error_message)
        {
            if (driver.findElements(xpath).isEmpty()) {
                throw new AssertionError("Element not found: " + error_message);
            }
        }

    }
