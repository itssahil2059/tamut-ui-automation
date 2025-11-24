package edu.tamut.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class WomenPage extends BasePage {

    @FindBy(linkText = "Make a Scholarship Donation")
    private WebElement makeScholarshipDonationLink;

    @FindBy(linkText = "Join Women for A&M-Texarkana")
    private WebElement joinWomenLink;

    public WomenPage(WebDriver driver) {
        super(driver);
    }

    public boolean isMakeScholarshipDonationDisplayed() {
        return makeScholarshipDonationLink.isDisplayed();
    }

    public boolean isJoinWomenDisplayed() {
        return joinWomenLink.isDisplayed();
    }

    public boolean titleContainsWomenForAandM() {
        return getTitle().contains("Women for A&M-Texarkana");
    }
}
