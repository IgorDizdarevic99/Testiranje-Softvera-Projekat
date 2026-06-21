package pages;

import constants.Constants;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import locators.Locators;
import org.openqa.selenium.WebDriver;

public class WikipediaHomePage extends BasePage {

    public WikipediaHomePage(WebDriver driver) {
        super(driver);
    }

    @Step("Otvori https://en.wikipedia.org/")
    public WikipediaHomePage open() {
        driver.get(Constants.WIKIPEDIA_URL);
        return this;
    }

    @Step("U polje za pretragu unesi '{text}'")
    public WikipediaHomePage typeToSearch(String text) {
        waitForClickable(Locators.WP_SEARCH_INPUT);
        clickByJs(Locators.WP_SEARCH_INPUT);
        driver.findElement(Locators.WP_SEARCH_INPUT).sendKeys(text);
        return this;
    }


    @Step("Klikni na dugme za pretragu")
    public NikolaTeslaPage searchNikolaTesla() {
        waitForClickable(Locators.WP_SEARCH_BTN).click();
        return new NikolaTeslaPage(driver);
    }

    @Step("Klikni na dugme za pretragu")
    public SearchPage searchSearchPage() {
        waitForClickable(Locators.WP_SEARCH_BTN).click();
        return new SearchPage(driver);
    }


    @Step("Klikni na 'Random article' u levom meniju")
    public RandomArticlePage clickRandomArticle(){
        waitForClickable(Locators.MAIN_MENU_DROPDOWN).click();
        try {
            Thread.sleep(1000);
        }
        catch (InterruptedException e){

        }
        waitForClickable(Locators.RANDOM_SEARCH_LINK).click();

        return new RandomArticlePage(driver);
    }

}
