package edu.tamut.tests;

import edu.tamut.pages.AlumniPage;
import edu.tamut.pages.HomePage;
import edu.tamut.pages.WomenPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AlumniWomenNavigationTest extends BaseTest {

    @Test
    public void verifyNavigationFromAlumniToWomenForPage() {
        HomePage home = new HomePage(driver);
        home.open();

        // 2 – click "Alumni & Friends" menu item
        AlumniPage alumniPage = home.openAlumniPageFromMenu();

        // 2.a–2.d – verify links on Alumni page
        Assert.assertTrue(alumniPage.isOrderAlumniBrickDisplayed(), "'Order Alumni Brick' not visible");
        Assert.assertTrue(alumniPage.isJoinAlumniAssociationDisplayed(), "'Join the Alumni Association' not visible");
        Assert.assertTrue(alumniPage.isUpdateAlumniInfoDisplayed(), "'Update Alumni Information' not visible");
        Assert.assertTrue(alumniPage.isWomenForLinkDisplayed(), "'Women for A&M-Texarkana' link not visible");

        // 3 – click Women for A&M–Texarkana link
        WomenPage womenPage = alumniPage.goToWomenForPage();

        // 3.a–3.c – verify links and title on Women page
        Assert.assertTrue(womenPage.isMakeScholarshipDonationDisplayed(),
                "'Make a Scholarship Donation' link not visible");
        Assert.assertTrue(womenPage.isJoinWomenDisplayed(),
                "'Join Women for A&M-Texarkana' link not visible");
        Assert.assertTrue(womenPage.titleContainsWomenForAandM(),
                "Title does not include 'Women for A&M-Texarkana'");
    }
}
