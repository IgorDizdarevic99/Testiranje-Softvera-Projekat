package pages;

import constants.Constants;
import io.qameta.allure.Step;
import locators.Locators;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

public class SearchPage extends BasePage{

    public SearchPage(WebDriver driver){
        super(driver);
    }

    @Step("Verifikuj da stranica prikazuje naslov 'Search results'")
    public SearchPage verifyTitle(){
        String title = waitForClickable(Locators.SEARCH_RESULTS_TITLE).getText();
        Assertions.assertTrue(title.equalsIgnoreCase(Constants.SEARCH_RESULTS_TEXT));
        return this;
    }

    @Step("Verifikuj da stranica sadrži poruku o nepostojanju rezultata")
    public SearchPage veryfyNoResultMsg(){
        Assertions.assertTrue(waitForClickable(Locators.RESULT_NOT_FOUND_MSG).isDisplayed());
        return this;
    }
}
