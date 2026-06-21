package tests;

import base.BaseTest;
import constants.Constants;
import org.junit.jupiter.api.Test;
import pages.WikipediaHomePage;

public class WikipediaTests extends BaseTest {


    @Test
    public void pretragaClankaINavigacijaLinkova(){
        new WikipediaHomePage(driver)
                .open()
                .typeToSearch(Constants.TC1_TEXT_TO_SEARCH)
                .searchNikolaTesla()
                .verifyTitle(Constants.TC1_TEXT_TO_SEARCH)
                .veryfySection(Constants.EARLY_YEARS_TEXT)
                .veryfyThatTextContains(Constants.SMILJAN_TEXT)
                .clickSerbsLink()
                .veryfyTitle(Constants.SERBS_TEXT);
    }


    @Test
    public void pretragaNepostojecegPojma(){
        new WikipediaHomePage(driver)
                .open()
                .typeToSearch(Constants.TC2_TEXT_TO_SEARCH)
                .searchSearchPage()
                .verifyTitle()
                .veryfyNoResultMsg();
    }


    @Test
    public void randomArticleVerifikacijaSadrzaja(){
        new WikipediaHomePage(driver)
                .open()
                .clickRandomArticle()
                .verifyUrlChangedComparedToBase()
                .verifyTitleIsNotEmpty()
                .verifyPageContainsAtLeastOneParagraph();
    }
}
