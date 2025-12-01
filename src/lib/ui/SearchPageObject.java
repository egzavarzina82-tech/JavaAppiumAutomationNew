package lib.ui;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;

public class SearchPageObject extends MainPageObject {

    private static final String
        SEARCH_INIT_ELEMENT = "org.wikipedia:id/search_container",
        SEARCH_INPUT = "org.wikipedia:id/search_src_text",
        SEARCH_INIT_ELEMENT_2 = "//*[@resource-id='org.wikipedia:id/page_list_item_title' and @text='Metallica discography']",
        SEARCH_RESULT = "//android.view.View[@content-desc='Metallica discography']",
        SEARCH_CANCEL_BUTTON = "org.wikipedia:id/search_close_btn";


    public SearchPageObject(AppiumDriver driver) {

        super(driver);
    }

    private String getResultSearchElement(String substring) {
        return "//*[@resource-id='org.wikipedia:id/page_list_item_title' and contains(@text, '" + substring + "')]";
    }

    public void initSearchInput() {
        this.waitForElementPresent(By.id(SEARCH_INIT_ELEMENT),
                "cannot find input element",
                5
        );
        this.waitForElementAndClick(By.id(SEARCH_INIT_ELEMENT),
                "cannot find and click element",
                5
        );
    }

    public void typeSearchLine(String search_line) {
        this.waitForElementAndSendKeys(By.id(SEARCH_INPUT),
                search_line,
                "cannot find and type into search input",
                5
        );
   }

   public void waitForSearchResult() {
        this.waitForElementPresent(By.xpath(SEARCH_INIT_ELEMENT_2),
                "Cannot find search result 'Metallica discography'",
                5
        );
        this.waitForElementAndClick(By.xpath(SEARCH_INIT_ELEMENT_2),
                "cannot find and click search result element",
                5
        );
   }

    public void waitForSearchTitle() {
        this.assertElementPresent(By.xpath(SEARCH_RESULT),
                "Article title is missing");

    }

    public void waitForCancelButtonToAppear() {
        this.waitForElementPresent(By.id(SEARCH_CANCEL_BUTTON),
                "Cannot search 'Cancel' button",
                5
        );
    }

    public void waitForCancelButtonToDissappear() {
        this.waitForElementNotPresent(
                By.id(SEARCH_CANCEL_BUTTON),
                "Search cancel button is still present",
                5
        );
    }


    public void waitForClickCancelSearch() {
        this.waitForElementAndClick(By.id(SEARCH_CANCEL_BUTTON),
                "Cannot find and click 'Cancel' button",
                5
        );
    }

    public void clickByArticleWithSubstring(String substring) {
        String search_result_xpath = getResultSearchElement(substring);
        this.waitForElementAndClick(By.xpath(search_result_xpath),
                "Cannot find and click search result with substring" + substring,
                10
        );

    }


}
