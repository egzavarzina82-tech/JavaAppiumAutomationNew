package lib.ui;
import io.appium.java_client.AppiumDriver;


public class WelcomePageObject extends MainPageObject {

    private static final String
    STEP_MORE_LEARN_LINK = "xpath://XCUIElementTypeButton[@name=\"Узнать подробнее о Википедии\"]",
    STEP_NEW_WAYS_TO_EXPLORE_TEXT = "xpath://XCUIElementTypeStaticText[@name=\"Новые способы изучения\"]",
    STEP_ADD_OR_EDIT_PREFERRED_LANG_LINK = "id:Искать на почти 300 языках",
    STEP_LEARN_MORE_ABOUT_DATA_COLLECTED_LINK = "xpath://XCUIElementTypeStaticText[@name=\"Узнать подробнее о сборе данных\"]",
    NEXT_LINK = "xpath://XCUIElementTypeButton[@name=\"Далее\"]",
    GET_STARTED_BUTTON = "xpath://XCUIElementTypeButton[@name=\"Начать\"]";


    public WelcomePageObject(AppiumDriver driver) {
        super(driver);
    }



    public void waitForLearnMoreLink() {
        this.waitForElementPresent(STEP_MORE_LEARN_LINK, "Cannot find 'Узнать подробнее о Википедии'", 10);
    }

    public void waitForNewWayToExplore() {
        this.waitForElementPresent(STEP_NEW_WAYS_TO_EXPLORE_TEXT, "Cannot find 'Новые способы изучения'", 10);
    }

    public void waitForAddOrEditPreferredLangText() {
        this.waitForElementPresent(STEP_ADD_OR_EDIT_PREFERRED_LANG_LINK, "Cannot find 'Искать почти на 300 языках'", 10);
    }

    public void waitForAboutDataCollectedText() {
        this.waitForElementPresent(STEP_LEARN_MORE_ABOUT_DATA_COLLECTED_LINK, "Cannot find 'Узнать подробнее о сборе данных'", 10);
    }

    public void waitForClickNextButton() {
        this.waitForElementAndClick(NEXT_LINK, "Cannot find button 'Далее'", 10);
    }

    public void waitForClickGetStartedButton() {
        this.waitForElementAndClick(GET_STARTED_BUTTON, "Cannot find button 'Начать'", 10);
    }
}
