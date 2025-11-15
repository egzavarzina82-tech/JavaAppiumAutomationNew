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
    public void saveArticlesToMyListAndSwipeOne() {

        waitForElementAndClick(
                By.id("org.wikipedia:id/search_container"),
                "Cannot find 'Search Wikipedia' input",
                5
        );

        waitForElementAndSendKeys(
                By.id("org.wikipedia:id/search_src_text"),
                "Java",
                "Cannot type into search field",
                5
        );


        waitForElementAndClick(
                By.xpath("//*[@resource-id='org.wikipedia:id/search_results_list']//*[@text='Object-oriented programming language']"),
                "Cannot find 'Search Wikipedia' input",
                5
        );


        waitForElementPresent(
                By.xpath("//android.view.View[@content-desc='Java (programming language)']"),
                "Cannot find article 'Java (programming language)'",
                5
        );

        waitForElementAndClick(
                By.xpath("//android.widget.TextView[@content-desc= 'Save']"),
                "Cannot find button to save on the down navbar",
                3
        );

        // Попробовать несколько вариантов — сначала id, потом текст
        if (isElementPresent(By.id("org.wikipedia:id/snackbar_action"), 3)) {
            waitForElementAndClick(By.id("org.wikipedia:id/snackbar_action"),
                    "Cannot find snackbar action", 5);
        } else if (isElementPresent(By.xpath("//*[@text='Add to reading list']"), 3)) {
            waitForElementAndClick(By.xpath("//*[@text='Add to reading list']"),
                    "Cannot find 'Add to reading list' by text", 5);
        } else if (isElementPresent(By.xpath("//*[@text='Add to list']"), 3)) {
            waitForElementAndClick(By.xpath("//*[@text='Add to list']"),
                    "Cannot find 'Add to list' by text", 5);
        } else {
            throw new RuntimeException("Add-to-list button was not found (checked several locators)");
        }


        waitForElementAndSendKeys(
                By.id("org.wikipedia:id/text_input"),
                "My list",
                "Cannot put text into article folder",
                5
        );

        waitForElementAndClick(
                By.id("android:id/button1"),
                "Cannot find system OK button",
                10
        );


        waitForElementAndClick(
                By.xpath("//android.widget.ImageButton[@content-desc='Navigate up']"),
                "Cannot close article, cannot find button up",
                5
        );


        // Удаляем результат первого поиска
        waitForElementAndClick(
                By.id("org.wikipedia:id/search_close_btn"),
                "Cannot find X button to cancel search",
                5
        );

    // Вводим слово Python (вторая статья)
        waitForElementAndSendKeys(
                By.id("org.wikipedia:id/search_src_text"),
                "Python",
                "Cannot find search input",
                5
        );

    // Нажимаем на статью с результатом поиска
        waitForElementAndClick(
                By.xpath("//*[@resource-id='org.wikipedia:id/search_results_list']//*[@text='General-purpose programming language']"),
                "Cannot find 'Search Wikipedia' input",
                5
        );

    // Проверяем, что открылась нужная нам статья
        waitForElementPresent(
                By.xpath("//android.view.View[@content-desc='Python (programming language)']"),
                "Cannot find article 'Python (programming language)'",
                5
        );


    // Нажимаем на нижнем баре на иконку Сохранить
        waitForElementAndClick(
                By.id("org.wikipedia:id/page_save"),
                "Cannot find Save button",
                5
        );

    // Закрываем возможный попап синхронизации
        closeSyncPopupIfPresent();


    // Нажимаем Add to list
        waitForElementAndClick(
                By.id("org.wikipedia:id/snackbar_action"),
                "Cannot find snackbar Add to list button",
                5
        );

    // Нажимаем на title 'My list'
        waitForElementAndClick(
                By.xpath("//*[@resource-id='org.wikipedia:id/item_title' and @text='My list']"),
                "Cannot find 'My list' in reading lists",
                5
        );


        // Дожидаемся пока snackbar убирается
        waitForSnackBarToDisappear();


    // Нажимаем на стрелку Назад, выходим на экран результатов поиска
        waitForElementAndClick(
                By.xpath("//android.widget.ImageButton[@content-desc='Navigate up']"),
                "Cannot close article, cannot find button up",
                5
        );

    // Еще раз нажимаем на стрелку Назад для выхода на главный экран
        waitForElementAndClick(
                By.xpath("//android.widget.ImageButton[@content-desc='Navigate up']"),
                "Cannot close article, cannot find button up",
                5
        );

        // Нажимаем таб Saved на нижнем баре
        waitForElementAndClick(
                By.xpath("//android.widget.TextView[@text='Saved']"),
                "Cannot find Saved tab",
                5
        );


        // Нажимаем на тайтл в списке
        waitForElementAndClick(
                By.xpath("//*[@resource-id='org.wikipedia:id/item_title' and @text='My list']"),
                "Cannot find saved list 'My list'",
                5
        );


        //  Выбираем статью, которую будем удалять
        waitForElementPresent(
                By.xpath("//*[@resource-id='org.wikipedia:id/page_list_item_title' and @text='Python (programming language)']"),
                "Cannot find saved article 'Python (programming language)'",
                5
        );



        // Свайпаем статью
        swipeElementToLeft(
                By.xpath("//*[@resource-id='org.wikipedia:id/page_list_item_title' and @text='Python (programming language)']"),
                "Cannot swipe article"
        );



        // проверяем, что статья с Питоном исчезла
        waitForElementNotPresent(
                By.xpath("//*[@resource-id='org.wikipedia:id/page_list_item_title' and @text='Python (programming language)']"),
                "Article is still visible after deletion",
                5
        );



        swipeUp(2000);

        //Нажимаем на статью с Java
        waitForElementAndClick(
                By.id("org.wikipedia:id/page_list_item_title"),
                        "Cannot find title article 'Java (programming language)'",
                        5
                );

        waitForElementNotPresent(
                By.xpath("//*[@content-desc='Java (programming language)']"),
                "Article's title is not 'Java (programming language)'",
                5
        );

    }



    private void closeSyncPopupIfPresent() {
        By syncPopupCloseButton = By.id("org.wikipedia:id/negativeButton");

        if (driver.findElements(syncPopupCloseButton).size() > 0) {
            driver.findElement(syncPopupCloseButton).click();
        }
    }


    // метод убирает всплывашку, которая говорит, что статья перемещена в мой список
    private void waitForSnackBarToDisappear() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("org.wikipedia:id/snackbar_action")));
        } catch (Exception e) {

        }
    }

    private WebElement waitForElementPresent(By by, String error_message, long timeoutSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, timeoutSeconds);
        wait.withMessage(error_message + "\n");
        return
                wait.until( ExpectedConditions.presenceOfElementLocated(by));
    }

    private WebElement waitForElementPresent(By by, String error_message) {
        return waitForElementPresent(by, error_message, 5);
    }

    private WebElement waitForElementAndClick(By by, String error_message, long timeoutInSeconds) {
        WebElement element = waitForElementPresent(by, error_message, timeoutInSeconds);
        element.click();
        return element;
    }


    private boolean isElementPresent(By by, long timeoutSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, timeoutSeconds);
            wait.until(ExpectedConditions.presenceOfElementLocated(by));
            return true;
        } catch (Exception e) {
            return false;
        }
    }



    private WebElement waitForElementAndSendKeys(By by, String value, String error_message, long timeoutInSeconds) {
        WebElement element = waitForElementPresent(by, error_message, timeoutInSeconds);
        element.sendKeys(value);
        return element;
    }

    private boolean waitForElementNotPresent(By by, String error_message, long timeoutInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, timeoutInSeconds);
        wait.withMessage(error_message + "\n");
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(by));
    }

    //Не работает с Appium2
    /*protected void swipeUp(int timeOfSwipe) {
        Dimension size = driver.manage().window().getSize();
        int x = size.width / 2;
        int start_y = (int) (size.height * 0.8);
        int end_y = (int) (size.height * 0.2);

        new TouchAction(driver)
                .press(PointOption.point(x, start_y))
                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(timeOfSwipe)))
                .moveTo(PointOption.point(x, end_y))
                .release()
                .perform();
   }*/

    protected void swipeUp(int timeOfSwipe) {
        Dimension size = driver.manage().window().getSize();

        int x = size.width / 2;
        int startY = (int) (size.height * 0.8);
        int endY = (int) (size.height * 0.2);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), x, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(timeOfSwipe), PointerInput.Origin.viewport(), x, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Arrays.asList(swipe));
    }


    protected void swipeUpQuick() {
        swipeUp(200);
    }


    protected void swipeUpToFindElement(By by, String error_message, int max_swipes) {
        int already_swiped = 0; while (driver.findElements(by).size() == 0) {
            if (already_swiped > max_swipes) {
                    waitForElementNotPresent(
                        by,
                        "Cannot find element by swipping up \n" + error_message,
                        0);
                return;
            }

            swipeUpQuick();
            ++already_swiped;
        }
    }

// не работает с Appium2
    /*protected void swipeElementToLeft(By by, String error_message) {
        WebElement element = waitForElementPresent(by, error_message, 10);

        int left_x = element.getLocation().getX();
        int right_x = left_x + element.getSize().getWidth();
        int upper_y = element.getLocation().getY();
        int lower_y = upper_y + element.getSize().getHeight();
        int middle_y = (upper_y + lower_y) / 2;

        TouchAction action = new TouchAction(driver);

        action
                .press(PointOption.point(right_x, middle_y))
                .waitAction(WaitOptions.waitOptions(Duration.ofMillis(300)))
                .moveTo(PointOption.point(left_x, middle_y))
                .release()
                .perform();
    }*/

    protected void swipeElementToLeft(By by, String error_message) {
        WebElement element = waitForElementPresent(by, error_message, 10);

        int leftX = element.getLocation().getX();
        int rightX = leftX + element.getSize().getWidth();
        int upperY = element.getLocation().getY();
        int lowerY = upperY + element.getSize().getHeight();
        int middleY = (upperY + lowerY) / 2;

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(), rightX, middleY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(300),
                PointerInput.Origin.viewport(), leftX, middleY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Arrays.asList(swipe));
    }

}
