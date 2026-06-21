package pages;

import constants.Constants;
import io.qameta.allure.Step;
import locators.Locators;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

public class RandomArticlePage extends BasePage {

    public RandomArticlePage(WebDriver driver){
        super(driver);
    }

    @Step("Verifikuj da se URL promenio u odnosu na početni")
    public RandomArticlePage verifyUrlChangedComparedToBase() {
        Assertions.assertFalse(
                Constants.WIKIPEDIA_URL.equalsIgnoreCase(driver.getCurrentUrl()));
        return this;
    }

    @Step("Verifikuj da naslov stranice nije prazan")
    public RandomArticlePage verifyTitleIsNotEmpty() {
        waitForVisible(Locators.PAGE_TITLE);
        Assertions.assertFalse(driver.findElement(Locators.PAGE_TITLE).getText().isEmpty());
        return this;
    }

    @Step("Verifikuj da stranica sadrži barem jedan paragraf teksta")
    public void verifyPageContainsAtLeastOneParagraph() {
        Assertions.assertFalse(driver.findElements(Locators.EXISTING_PARAGRAPH).isEmpty());
        //Assertions.assertTrue(driver.findElements(Locators.EXISTING_PARAGRAPH).isEmpty());

    }
}
