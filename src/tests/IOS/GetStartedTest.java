package tests.IOS;

import lib.IOSTestCase;
import lib.ui.WelcomePageObject;
import org.junit.Test;

public class GetStartedTest extends IOSTestCase {

    @Test
    public void testPassThroughWelcome() {
        WelcomePageObject WelcomePage = new WelcomePageObject(driver);

        WelcomePage.waitForLearnMoreLink();
        WelcomePage.waitForClickNextButton();

        WelcomePage.waitForNewWayToExplore();
        WelcomePage.waitForClickNextButton();

        WelcomePage.waitForAddOrEditPreferredLangText();
        WelcomePage.waitForClickNextButton();

        WelcomePage.waitForAboutDataCollectedText();
        WelcomePage.waitForClickGetStartedButton();

    }
}
