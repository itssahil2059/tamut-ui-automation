package edu.tamut.tests;

import edu.tamut.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ComputerScienceNavigationTest extends BaseTest {

    @Test
    public void verifyComputerScienceFromMainPageAndVisitUs() {
        HomePage home = new HomePage(driver);
        home.open();

        // Academics -> Academic Programs
        home.openComputerScienceFromAcademics();

        // 1) Verify Academic Programs page is open
        Assert.assertTrue(
                driver.getTitle().contains("Academic Programs"),
                "Did not navigate to the Academic Programs page"
        );

        // 2) Verify "Computer Science" appears somewhere on that page
        Assert.assertTrue(
                driver.getPageSource().contains("Computer Science"),
                "Computer Science program not found on Academic Programs page"
        );
    }
}
