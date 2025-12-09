package lib.ui;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class ArticlePageObject extends MainPageObject {

    private static final String
            TITLE = "xpath://android.view.View[@content-desc]",
            SAVE_BUTTON = "xpath://android.widget.TextView[@content-desc='Save']",
            ADD_TO_MY_LIST_BUTTON = "id:org.wikipedia:id/snackbar_action",
            OK_BUTTON = "id:android:id/button1",
            MY_LIST_BUTTON_TPL = "xpath://*[@resource-id='org.wikipedia:id/item_title' and @text='{FOLDER_NAME}']",
            BACK_BUTTON = "xpath://android.widget.ImageButton[@content-desc='Navigate up']";


    public ArticlePageObject(AppiumDriver driver) {
        super(driver);
    }

    /* TEMPLATE METHODS */
    private String getFolderXpath(String folderName) {
        return MY_LIST_BUTTON_TPL.replace("{FOLDER_NAME}", folderName);
    }
    /* ================= */

    public WebElement waitForTitleElement() {
        return this.waitForElementPresent(
                TITLE,
                "Cannot find article title",
                10
        );
    }

    public String getArticleTitle() {
        WebElement titleElement = waitForTitleElement();
        return titleElement.getAttribute("content-desc");
    }

    public void addArticleToMyList(String folderName) {

        this.waitForElementAndClick(
                SAVE_BUTTON,
                "Cannot find Save button",
                5
        );

        this.waitForElementAndClick(
                ADD_TO_MY_LIST_BUTTON,
                "Cannot find snackbar action",
                5
        );

        this.waitForElementAndSendKeys(
                "org.wikipedia:id/text_input",
                folderName,
                "Cannot type into folder input",
                5
        );

        this.waitForElementAndClick(
                OK_BUTTON,
                "Cannot find OK button",
                5
        );

        this.waitForElementAndClick(
                BACK_BUTTON,
                "Cannot close article (back button not found)",
                5
        );
    }

    public void addArticleToMyListSecondArticle(String folderName) {

        this.waitForElementAndClick(
                "org.wikipedia:id/page_save",
                "Cannot find Save button",
                5
        );

        this.closeSyncPopupIfPresent();

        // click "Add to list"
        this.waitForElementAndClick(
                ADD_TO_MY_LIST_BUTTON,
                "Cannot find snackbar Add to list",
                5
        );

        // click My list
        this.waitForElementAndClick(
                getFolderXpath(folderName),
                "Cannot find folder: " + folderName,
                5
        );

        this.waitForSnackBarToDisappear();
    }

}
