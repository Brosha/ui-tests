package mobile.pages;

import io.appium.java_client.AppiumBy;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class WikipediaMainPage {

    private final RemoteWebDriver driver;

    private final By searchContainer = By.id("org.wikipedia:id/search_container");
    private final By searchInput = By.id("org.wikipedia:id/search_src_text");
    private final By resultTitle = By.id("org.wikipedia:id/page_list_item_title");

    public WikipediaMainPage(RemoteWebDriver driver) {
        this.driver = driver;
    }

    public void openSearch() {
        // Если уже открыт экран поиска и доступно поле ввода, просто кликаем по нему
        if (!driver.findElements(searchInput).isEmpty()) {
            driver.findElement(searchInput).click();
            return;
        }
        // Иначе открываем поиск через контейнер на главном экране
        driver.findElement(searchContainer).click();
    }

    public void typeSearchText(String text) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        for (int attempt = 0; attempt < 3; attempt++) {
            try {
                WebElement input = wait.until(
                        ExpectedConditions.elementToBeClickable(searchInput)
                );
                input.clear();
                input.sendKeys(text);
                return;
            } catch (StaleElementReferenceException ignored) {
                // поле поиска перерисовалось — пробуем заново
            }
        }
        throw new RuntimeException("Failed to type into search input: element is stale or not clickable");
    }

    public List<WebElement> getSearchResults() {
        return driver.findElements(resultTitle);
    }

    public String getFirstResultText() {
        return getSearchResults().get(0).getText();
    }

    public void openFirstResult() {
        getSearchResults().get(0).click();
    }

    /**
     * Проверяет, есть ли на текущем экране любой текст, содержащий указанный фрагмент.
     * Это менее хрупко, чем завязываться на конкретный id заголовка статьи.
     */
    public boolean isTextPresentOnPage(String text) {
        WebElement el = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.presenceOfElementLocated(
                        AppiumBy.androidUIAutomator(
                                "new UiSelector().textContains(\"" + text + "\")"
                        )
                ));
        return el != null;
    }
}
