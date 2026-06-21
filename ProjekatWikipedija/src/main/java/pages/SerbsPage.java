package pages;

import io.qameta.allure.Step;
import locators.Locators;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

public class SerbsPage extends BasePage {

    public SerbsPage (WebDriver driver) {
        super(driver);
    }

    @Step("Verifikuj da novi naslov stranice glasi '{text}'")
    public SerbsPage veryfyTitle(String text){
        String title =  waitForClickable(Locators.PAGE_TITLE).getText();
        Assertions.assertTrue(text.equalsIgnoreCase(title));
        //Assertions.assertEquals(text, title);
        return this;
    }
}
