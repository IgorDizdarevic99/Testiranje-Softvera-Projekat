package locators;

import org.openqa.selenium.By;

public class Locators {


    //Test Case 1 - Pretraga članka i navigacija kroz linkove:
    //public static final By WP_SEARCH_INPUT = By.xpath("//input[@class='cdx-text-input__input' and @accesskey='f']");
    public static final By WP_SEARCH_INPUT = By.xpath("(//input[@placeholder='Search Wikipedia'])[1]");
    public static final By WP_SEARCH_BTN = By.xpath("(//button[@class='cdx-button cdx-button--action-default cdx-button--weight-normal cdx-button--size-medium cdx-button--framed cdx-search-input__end-button'])[1]");
    public static final By PAGE_TITLE = By.xpath("(//span[@class=\"mw-page-title-main\"])[1]");
    public static final By EARLY_YEARS = By.xpath("//h2[@id='Early_years']");
    public static final By INFOBOX = By.xpath("(//figcaption)[1]");
    public static final By SERBS_LINK = By.xpath("//a[@href='/wiki/Serbs']");
    //public static final By SERBS_TITLE = By.xpath("(//span[@class='mw-page-title-main'])[1]");


    //Test Case 2 - Pretraga nepostojećeg pojma:
    public static final By SEARCH_RESULTS_TITLE = By.xpath("//h1[@id='firstHeading']");
    public static final By RESULT_NOT_FOUND_MSG = By.xpath("//p[@class='mw-search-nonefound']");


    //Test Case 3 - Random article — verifikacija sadržaja
//    public static final By MAIN_MENU_DROPDOWN = By.xpath("//input[@id='vector-main-menu-dropdown-checkbox']");
    public static final By MAIN_MENU_DROPDOWN = By.xpath("(//nav[@class='vector-main-menu-landmark'])[1]");
    public static final By RANDOM_SEARCH_LINK = By.xpath("//a[@href='/wiki/Special:Random']");
    //public static final By RANDOM_SEARCH_LINK = By.xpath("//a[@href='/wiki/Special:Random']");
    public static final By EXISTING_PARAGRAPH = By.xpath("(//a/ancestor::p[1])[1]");
    //public static final By EXISTING_PARAGRAPH = By.xpath("//p");  // -- Nasumično je pravilo neke greske na nekim stranicama
}
