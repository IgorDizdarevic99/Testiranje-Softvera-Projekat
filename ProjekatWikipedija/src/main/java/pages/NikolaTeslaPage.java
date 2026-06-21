package pages;

import io.qameta.allure.Step;
import locators.Locators;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

public class NikolaTeslaPage extends BasePage {

    public NikolaTeslaPage(WebDriver driver) {
        super(driver);
    }

    @Step("Verifikuj da naslov stranice glasi '{text}'")
    public NikolaTeslaPage verifyTitle(String text){
        String title =  waitForClickable(Locators.PAGE_TITLE).getText();
        Assertions.assertEquals(text, title);
        return this;
    }

    @Step("Verifikuj da sekcija '{text}' postoji na stranici")
    public NikolaTeslaPage veryfySection(String text){
        String section = waitForClickable(Locators.EARLY_YEARS).getText();
        Assertions.assertTrue(text.equalsIgnoreCase(section));
        //Assertions.assertEquals(section, text);
        return this;
    }

    @Step("Verifikuj da infobox sadrži podatak '{text}'")
    public NikolaTeslaPage veryfyThatTextContains(String text){
        String infoboxText = waitForClickable(Locators.INFOBOX).getText();
        Assertions.assertTrue(infoboxText.contains(text));
        return this;
    }

    @Step("Klikni na link 'Serbs' unutar teksta članka")
    public SerbsPage clickSerbsLink(){
        waitForClickable(Locators.SERBS_LINK).click();
        return new SerbsPage(driver);
    }

//    public SerbsPage clickSerbsLink(){
//        waitForClickable(Locators.SERBS_LINK).click();
//        return new SerbsPage(driver);
//    }
}