package web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private final WebDriver driver;
    private static final String URL = "https://the-internet.herokuapp.com/";

    private final By heading = By.tagName("h1");
    private final By formAuthLink = By.linkText("Form Authentication");
    private final By checkboxesLink = By.linkText("Checkboxes");
    private final By dropdownLink = By.linkText("Dropdown");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get(URL);
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getHeadingText() {
        return driver.findElement(heading).getText();
    }

    public void goToFormAuth() {
        driver.findElement(formAuthLink).click();
    }

    public void goToCheckboxes() {
        driver.findElement(checkboxesLink).click();
    }

    public void goToDropdown() {
        driver.findElement(dropdownLink).click();
    }
}
