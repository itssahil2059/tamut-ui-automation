package edu.tamut.tests;

import edu.tamut.pages.HomePage;
import edu.tamut.pages.WomenPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WomenSearchTest extends BaseTest {

    @Test
    public void verifyWomenPageShownInSearch() {
        HomePage home = new HomePage(driver);
        home.open();

        // Search for "Women"
        home.search("Women");

        // 2.a – link containing "Women tamut" / "Women for A&M-Texarkana"
        WebElement womenLink = driver.findElement(By.partialLinkText("Women for A&M"));
        Assert.assertTrue(womenLink.isDisplayed(), "Women for A&M-Texarkana link not shown in search results");

        // 3 – click first link which contains "Women"
        womenLink.click();

        WomenPage womenPage = new WomenPage(driver);

        // 3.a–3.c – verify links and title
        Assert.assertTrue(womenPage.isMakeScholarshipDonationDisplayed(),
                "'Make a Scholarship Donation' link not visible");
        Assert.assertTrue(womenPage.isJoinWomenDisplayed(),
                "'Join Women for A&M-Texarkana' link not visible");
        Assert.assertTrue(womenPage.titleContainsWomenForAandM(),
                "Title does not include 'Women for A&M-Texarkana'");
    }
}
