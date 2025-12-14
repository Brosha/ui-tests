package web.tests;

import base.BaseWebTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import web.pages.CheckboxesPage;
import web.pages.DropdownPage;
import web.pages.FormAuthPage;
import web.pages.HomePage;

public class WebSmokeTests extends BaseWebTest {

    private HomePage homePage;

    @BeforeMethod
    public void openHomePage() {
        homePage = new HomePage(driver);
        homePage.open();
    }

    @Test
    public void homePageHasCorrectTitleAndHeading() {
        Assert.assertEquals(homePage.getTitle(), "The Internet");
        Assert.assertEquals(homePage.getHeadingText(), "Welcome to the-internet");
    }

    @Test
    public void navigationToFormAuthOpensLoginPage() {
        homePage.goToFormAuth();
        FormAuthPage formAuthPage = new FormAuthPage(driver);
        Assert.assertEquals(formAuthPage.getHeadingText(), "Login Page");
    }

    @Test
    public void successfulLoginShowsSuccessMessage() {
        homePage.goToFormAuth();
        FormAuthPage formAuthPage = new FormAuthPage(driver);
        formAuthPage.login("tomsmith", "SuperSecretPassword!");
        Assert.assertTrue(
                formAuthPage.getFlashText().contains("You logged into a secure area!"),
                "Flash message does not contain success text"
        );
    }

    @Test
    public void checkboxCanBeCheckedAndUnchecked() {
        homePage.goToCheckboxes();
        CheckboxesPage page = new CheckboxesPage(driver);

        page.setFirstCheckbox(true);
        Assert.assertTrue(page.isFirstCheckboxSelected(), "Checkbox must be selected");

        page.setFirstCheckbox(false);
        Assert.assertFalse(page.isFirstCheckboxSelected(), "Checkbox must be unselected");
    }

    @Test
    public void dropdownCanSelectOption() {
        homePage.goToDropdown();
        DropdownPage dropdownPage = new DropdownPage(driver);

        dropdownPage.selectByValue("1");
        Assert.assertEquals(dropdownPage.getSelectedText(), "Option 1");
    }
}
