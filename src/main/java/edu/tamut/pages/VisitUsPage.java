package edu.tamut.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class VisitUsPage extends BasePage {

    @FindBy(linkText = "Upcoming Events")
    private WebElement upcomingEventsLink;

    @FindBy(linkText = "Schedule a Campus Tour")
    private WebElement scheduleTourLink;

    @FindBy(linkText = "Virtual Tour")
    private WebElement virtualTourLink;

    public VisitUsPage(WebDriver driver) {
        super(driver);
    }

    public boolean isUpcomingEventsVisible() {
        return upcomingEventsLink.isDisplayed();
    }

    public boolean isScheduleTourVisible() {
        return scheduleTourLink.isDisplayed();
    }

    public boolean isVirtualTourVisible() {
        return virtualTourLink.isDisplayed();
    }
}
