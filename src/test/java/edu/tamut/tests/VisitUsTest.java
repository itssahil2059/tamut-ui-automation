package edu.tamut.tests;

import edu.tamut.pages.HomePage;
import edu.tamut.pages.VisitUsPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class VisitUsTest extends BaseTest {

    @Test
    public void verifyVisitUsFromAboutMenu() {
        HomePage home = new HomePage(driver);
        home.open();

        VisitUsPage visit = home.openVisitUsFromAbout();

        Assert.assertTrue(visit.isUpcomingEventsVisible(), "Upcoming Events link not visible");
        Assert.assertTrue(visit.isScheduleTourVisible(), "Schedule a Campus Tour link not visible");
        Assert.assertTrue(visit.isVirtualTourVisible(), "Virtual Tour link not visible");
        Assert.assertTrue(visit.getTitle().contains("Visit Us"), "Page title does not contain 'Visit Us'");
    }
}
