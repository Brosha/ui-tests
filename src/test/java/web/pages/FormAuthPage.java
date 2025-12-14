package web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FormAuthPage {

    private final WebDriver driver;

    private final By heading = By.tagName("h2");
    private final By usernameInput = By.id("username");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By flashMessage = By.id("flash");

    public FormAuthPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getHeadingText() {
        return driver.findElement(heading).getText();
    }

    public void login(String username, String password) {
        driver.findElement(usernameInput).clear();
        driver.findElement(usernameInput).sendKeys(username);
        driver.findElement(passwordInput).clear();
        driver.findElement(passwordInput).sendKeys(password);
        driver.findElement(loginButton).click();
    }

    public String getFlashText() {
        return driver.findElement(flashMessage).getText();
    }
}
