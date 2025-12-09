package tests;

import lib.CoreTestCase;
import lib.ui.*;
import org.junit.Before;
import org.junit.Test;

public class FirstTest extends CoreTestCase {

    private MainPageObject MainPageObject;

    @Before
    public void setUp() throws Exception {
        super.setUp();
        MainPageObject = new MainPageObject(driver);
    }

    @Test
    public void testArticleTitleAssert() {

        SearchPageObject SearchPageObject = new SearchPageObject(driver);

        SearchPageObject.initSearchInput();
        SearchPageObject.typeSearchLine("Metallica discography");
        SearchPageObject.waitForSearchResult();
        SearchPageObject.waitForSearchTitle();
    }

    @Test
    public void testCancelSearch() {

        SearchPageObject SearchPageObject = new SearchPageObject(driver);

        SearchPageObject.initSearchInput();
        SearchPageObject.typeSearchLine("Metallica discography");
        SearchPageObject.waitForCancelButtonToAppear();
        SearchPageObject.waitForClickCancelSearch();
        SearchPageObject.waitForCancelButtonToDissappear();

    }

    @Test
    public void testSaveArticlesToMyListAndSwipeOne() {

        SearchPageObject search = new SearchPageObject(driver);
        ArticlePageObject article = new ArticlePageObject(driver);
        NavigationPageObject navigation = new NavigationPageObject(driver);
        SavedListPageObject savedList = new SavedListPageObject(driver);



        // Ищем первую статью
        search.initSearchInput();
        search.typeSearchLine("Java");
        search.clickByArticleWithSubstring("Java (programming language)");

        article.waitForTitleElement();
        article.addArticleToMyList("My list"); // -> большой метод, где сохраняем первую статью в список

        //  Возвращаемся на экран поиска
        navigation.clickBackButton(); // article → results

        // Ищем вторую статью - Python
        search.initSearchInput();
        search.typeSearchLine("Python");
        search.clickByArticleWithSubstring("Python (programming language)");

        article.waitForTitleElement();
        article.addArticleToMyListSecondArticle("My list"); // -> большой метод, добавляем статью в список

        // Нужно 2 раза Back, чтобы выйти на главный экран
        navigation.clickBackButton();
        navigation.clickBackButton();


        // удаляем статью свайпом из списка
        navigation.openSavedTab();

        savedList.openMyList();
        savedList.waitForArticlePresent("Python (programming language)");
        savedList.deleteArticleBySwipe("Python (programming language)");
        savedList.assertArticleNotPresent("Python (programming language)");

        savedList.openArticle("Java (programming language)");

    }
}


