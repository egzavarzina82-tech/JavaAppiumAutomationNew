import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URL;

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
   public void searchResults() {
       waitForElementByXpathAndClick(
               "//*[contains(@text,'Search Wikipedia')]",
               "Cannot find search input",
               5
       );

       waitForElementByXpathAndSendKeys(
               "//*[contains(@text, 'Search Wikipedia')]",
               "Nobel",
               "Cannot find search input",
               5
       );

       waitForElementPresentByXpath(
               "//*[@resource-id='org.wikipedia:id/search_results_list']//*[@text='Prizes established by Alfred Nobel in 1895']",
               "Cannot find Prizes by Alfred Nobel title searching by Nobel",
               15
       );

      waitForElementByIdAndClick(
              "org.wikipedia:id/search_close_btn",
              "Cannot find close button after search",
              5
       );

   }


    @Test
    public void testCancelSearch() {
        // 1. Нажимаем на строку поиска
        waitForElementByIdAndClick(
                "org.wikipedia:id/search_container",
                "Cannot find search field",
                5
        );

        // 2. Вводим текст
        waitForElementByXpathAndSendKeys(
                "//*[@resource-id='org.wikipedia:id/search_src_text']",
                "Nobel",
                "Cannot find search input field",
                5
        );

        // 3. Проверяем, что появились результаты
        waitForElementPresentByXpath(
                "//*[@resource-id='org.wikipedia:id/search_results_list']",
                "Cannot find search results list",
                10
        );

        // 4. Нажимаем на крестик (очистка поиска)
        waitForElementByIdAndClick(
                "org.wikipedia:id/search_close_btn",
                "Cannot find X button to cancel search",
                5
        );

        // 5. Проверяем, что крестик исчез
        waitForElementNotPresent(
                "org.wikipedia:id/search_close_btn",
                "X is still present on the page",
                5
        );

        // 6. Проверяем, что снова видим поле "Search Wikipedia" — вернулись на главный экран
        waitForElementPresentByXpath(
                "//*[contains(@text,'Search Wikipedia')]",
                "Cannot return to main screen after closing search",
                5
        );
    }





    private WebElement waitForElementPresentByXpath(String xpath, String error_message, long timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, timeoutSeconds);
        wait.withMessage(error_message + "\n");
        By by = By.xpath(xpath);
        return wait.until(
                ExpectedConditions.presenceOfElementLocated(by));
    }

    private WebElement waitForElementPresentByXpath(String xpath, String error_message) {
        return waitForElementPresentByXpath(xpath, error_message, 5);
    }

    private WebElement waitForElementByXpathAndClick(String xpath, String error_message, long timeoutInSeconds) {
        WebElement element = waitForElementPresentByXpath(xpath, error_message, timeoutInSeconds);
        element.click();
        return element;
    }

    private WebElement waitForElementByXpathAndSendKeys(String xpath, String value, String error_message, long timeoutInSeconds) {
        WebElement element = waitForElementPresentByXpath(xpath, error_message, timeoutInSeconds);
        element.sendKeys(value);
        return element;
    }
    private WebElement waitForElementPresentById(String id, String error_message, long timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, timeoutSeconds);
        wait.withMessage(error_message + "\n");
        By by = By.id(id);
        return wait.until(
                ExpectedConditions.presenceOfElementLocated(by));
    }

    private void waitForElementByIdAndClick(String id, String error_message, long timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, timeoutInSeconds);
        wait.withMessage(error_message + "\n");
        By by = By.id(id);
        wait.until(ExpectedConditions.elementToBeClickable(by)).click();
    }


    private boolean waitForElementNotPresent(String id, String error_message, long timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, timeoutInSeconds);
        wait.withMessage(error_message + "\n");
        By by = By.id(id);
        return wait.until(
                ExpectedConditions.invisibilityOfElementLocated(by)
        );

    }
}