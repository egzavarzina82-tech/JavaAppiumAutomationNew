package lib;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import junit.framework.TestCase;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.URL;

public class CoreTestCase extends TestCase {

    protected AppiumDriver driver;
    private static final String PLATFORM_ANDROID = "android";
    private static final String PLATFORM_IOS = "ios";
    private static final String APPIUM_URL = "http://127.0.0.1:4723";

    @Override
    protected void setUp() throws Exception {
        super.setUp();

        DesiredCapabilities capabilities = getCapabilitiesByPlatformEnv();
        driver = getDriverByPlatform(capabilities);
    }

    @Override
    protected void tearDown() throws Exception {
        driver.quit();
        super.tearDown();
    }

    private DesiredCapabilities getCapabilitiesByPlatformEnv() throws Exception {

        String platform = System.getenv("PLATFORM");

        if (platform == null) {
            throw new Exception("PLATFORM environment variable is not set!");
        }

        DesiredCapabilities capabilities = new DesiredCapabilities();

        if (platform.equals(PLATFORM_ANDROID)) {

            capabilities.setCapability("platformName", "Android");
            capabilities.setCapability("appium:deviceName", "And80");
            capabilities.setCapability("appium:platformVersion", "8.0");
            capabilities.setCapability("appium:automationName", "UiAutomator2");
            capabilities.setCapability("appium:appPackage", "org.wikipedia");
            capabilities.setCapability("appium:appActivity", ".main.MainActivity");
            capabilities.setCapability("appium:noReset", true);

        } else if (platform.equals(PLATFORM_IOS)) {

            capabilities.setCapability("platformName", "iOS");
            capabilities.setCapability("appium:deviceName", "iPhone 16 Pro");
            capabilities.setCapability("appium:platformVersion", "18.1");
            capabilities.setCapability("appium:automationName", "XCUITest");
            capabilities.setCapability("appium:app",
                    "/Users/elenazavarzina/Desktop/JavaAppiumAutomationNew/JavaAppiumAutomationNew/apks/Wikipedia.app");

        } else {
            throw new Exception("Unknown platform: " + platform);
        }

        return capabilities;
    }

    private AppiumDriver getDriverByPlatform(DesiredCapabilities capabilities) throws Exception {

        String platform = System.getenv("PLATFORM");

        if (platform.equals(PLATFORM_ANDROID)) {
            return new AndroidDriver(new URL(APPIUM_URL), capabilities);

        } else if (platform.equals(PLATFORM_IOS)) {
            return new IOSDriver(new URL(APPIUM_URL), capabilities);

        } else {
            throw new Exception("Cannot create driver. Unknown platform: " + platform);
        }
    }
}
