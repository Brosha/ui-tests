package mobile.tests;

import base.BaseMobileTest;
import mobile.pages.WikipediaMainPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class WikipediaTests extends BaseMobileTest {

    private WikipediaMainPage wiki;

    @BeforeMethod
    public void prepare() throws InterruptedException {
        goToMainScreen();
        wiki = new WikipediaMainPage(driver);
    }

    @Test
    public void searchShowsResults() {
        String query = "Appium";

        wiki.openSearch();
        wiki.typeSearchText(query);

        Assert.assertTrue(
                wiki.getSearchResults().size() > 0,
                "Search results should not be empty"
        );
    }

    @Test
    public void openArticleAndCheckTitle() {
        String query = "Java";

        wiki.openSearch();
        wiki.typeSearchText(query);

        Assert.assertTrue(
                wiki.getSearchResults().size() > 0,
                "Search results should not be empty"
        );

        String firstResultText = wiki.getFirstResultText();
        wiki.openFirstResult();

        boolean relatedToResultOrQuery =
                wiki.isTextPresentOnPage(firstResultText) ||
                        wiki.isTextPresentOnPage(query);

        Assert.assertTrue(
                relatedToResultOrQuery,
                "Article page should contain either first search result text or query text. " +
                        "Result: " + firstResultText + ", query: " + query
        );
    }

    @Test
    public void articleHasTitleVisible() {
        String query = "Selenium";

        wiki.openSearch();
        wiki.typeSearchText(query);

        Assert.assertTrue(
                wiki.getSearchResults().size() > 0,
                "Search results should not be empty"
        );

        wiki.openFirstResult();

        Assert.assertTrue(
                wiki.isTextPresentOnPage(query),
                "Article page should contain text 'Selenium'"
        );
    }

    private void goToMainScreen() throws InterruptedException {
        for (int i = 0; i < 3; i++) {
            if (isElementPresent(By.id("org.wikipedia:id/search_container"))
                    || isElementPresent(By.id("org.wikipedia:id/search_src_text"))) {
                return;
            }
            driver.navigate().back();
            Thread.sleep(1000);
        }

        skipOnboardingIfPresent();
    }

    private boolean isElementPresent(By locator) {
        return !driver.findElements(locator).isEmpty();
    }
}
