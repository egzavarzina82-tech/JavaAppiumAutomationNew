package lib.ui;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class SavedListPageObject extends MainPageObject {

    private static final String
            MY_LIST_TITLE = "//*[@resource-id='org.wikipedia:id/item_title' and @text='My list']",
            ARTICLE_BY_TITLE_TPL = "//*[@resource-id='org.wikipedia:id/page_list_item_title' and @text='{TITLE}']";

    public SavedListPageObject(AppiumDriver driver) {
        super(driver);
    }

    private By getSavedArticleByTitle(String title) {
        String locator = ARTICLE_BY_TITLE_TPL.replace("{TITLE}", title);
        return By.xpath(locator);
    }

    public void openMyList() {
        this.waitForElementAndClick(
                By.xpath(MY_LIST_TITLE),
                "Cannot find saved list 'My list'",
                5
        );
    }

    public void waitForArticlePresent(String title) {
        this.waitForElementPresent(
                getSavedArticleByTitle(title),
                "Cannot find saved article '" + title + "'",
                5
        );
    }

    public void deleteArticleBySwipe(String title) {
        this.swipeElementToLeft(
                getSavedArticleByTitle(title),
                "Cannot swipe article '" + title + "'"
        );
    }

    public void assertArticleNotPresent(String title) {
        this.waitForElementNotPresent(
                getSavedArticleByTitle(title),
                "Article '" + title + "' is still visible after deletion",
                5
        );
    }

    public void openArticle(String title) {
        this.waitForElementAndClick(
                getSavedArticleByTitle(title),
                "Cannot open saved article '" + title + "'",
                5
        );
    }
}

