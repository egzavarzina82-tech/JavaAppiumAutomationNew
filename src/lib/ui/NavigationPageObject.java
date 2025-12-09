package lib.ui;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class NavigationPageObject extends MainPageObject {

    private static final String
            BACK_BUTTON = "xpath://android.widget.ImageButton[@content-desc='Navigate up']",
            SAVED_TAB = "xpath://android.widget.TextView[@text='Saved']";

    public NavigationPageObject(AppiumDriver driver) {
        super(driver);
    }

    public void clickBackButton() {
        this.waitForElementAndClick(
                BACK_BUTTON,
                "Cannot find 'Navigate up' button",
                5
        );
    }

    public void openSavedTab() {
        this.waitForElementAndClick(
                SAVED_TAB,
                "Cannot find Saved tab on bottom navigation",
                5
        );
    }
}
