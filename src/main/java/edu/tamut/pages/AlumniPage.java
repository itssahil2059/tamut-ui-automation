package edu.tamut.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AlumniPage extends BasePage {

    @FindBy(linkText = "Order Alumni Brick")
    private WebElement orderAlumniBrickLink;

    @FindBy(linkText = "Join the Alumni Association")
    private WebElement joinAlumniAssociationLink;

    @FindBy(linkText = "Update Alumni Information")
    private WebElement updateAlumniInfoLink;

    @FindBy(linkText = "Women for A&M-Texarkana")
    private WebElement womenForLink;

    public AlumniPage(WebDriver driver) {
        super(driver);
    }

    public boolean isOrderAlumniBrickDisplayed() {
        return orderAlumniBrickLink.isDisplayed();
    }

    public boolean isJoinAlumniAssociationDisplayed() {
        return joinAlumniAssociationLink.isDisplayed();
    }

    public boolean isUpdateAlumniInfoDisplayed() {
        return updateAlumniInfoLink.isDisplayed();
    }

    public boolean isWomenForLinkDisplayed() {
        return womenForLink.isDisplayed();
    }

    public WomenPage goToWomenForPage() {
        womenForLink.click();
        return new WomenPage(driver);
    }
}
