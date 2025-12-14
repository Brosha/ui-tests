package web.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckboxesPage {

    private final WebDriver driver;

    private final By checkboxes = By.cssSelector("#checkboxes input[type='checkbox']");

    public CheckboxesPage(WebDriver driver) {
        this.driver = driver;
    }

    private WebElement getCheckbox(int index) {
        List<WebElement> list = driver.findElements(checkboxes);
        return list.get(index);
    }

    public void setFirstCheckbox(boolean value) {
        WebElement checkbox = getCheckbox(0);
        if (checkbox.isSelected() != value) {
            checkbox.click();
        }
    }

    public boolean isFirstCheckboxSelected() {
        return getCheckbox(0).isSelected();
    }
}
