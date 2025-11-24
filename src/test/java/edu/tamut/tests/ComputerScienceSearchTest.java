package edu.tamut.tests;

import edu.tamut.pages.ComputerSciencePage;
import edu.tamut.pages.HomePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ComputerScienceSearchTest extends BaseTest {

    @Test
    public void verifyComputerScienceSearch() {
        HomePage home = new HomePage(driver);
        home.open();

        // Search for "Computer Science"
        home.search("Computer Science");

        // 2.a – link containing text "Computer Science" is displayed
        WebElement csLink = driver.findElement(By.partialLinkText("Computer Science"));
        Assert.assertTrue(csLink.isDisplayed(), "Computer Science link not displayed in search results");

        // 3 – click first link which contains "Computer Science"
        csLink.click();

        ComputerSciencePage csPage = new ComputerSciencePage(driver);

        // 3.a–3.d – verify 4 links on department page
        Assert.assertTrue(csPage.isAccreditationDisplayed(), "Accreditation link not visible");
        Assert.assertTrue(csPage.isFacultyDisplayed(), "Faculty link not visible");
        Assert.assertTrue(csPage.isApplyHereDisplayed(), "Apply Here link not visible");
        Assert.assertTrue(csPage.isVisitUsDisplayed(), "Visit Us link not visible");

        // 4 – click Visit Us and verify Visit Us page title (we’ll just check navigation in TC3)
    }
}
