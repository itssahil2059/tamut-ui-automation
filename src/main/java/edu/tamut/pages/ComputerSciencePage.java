package edu.tamut.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ComputerSciencePage extends BasePage {

    @FindBy(linkText = "Accreditation")
    private WebElement accreditationLink;

    @FindBy(linkText = "Faculty")
    private WebElement facultyLink;

    @FindBy(linkText = "Apply Here")
    private WebElement applyHereLink;

    @FindBy(linkText = "Visit Us")
    private WebElement visitUsLink;

    public ComputerSciencePage(WebDriver driver) {
        super(driver);
    }

    public boolean isAccreditationDisplayed() {
        return accreditationLink.isDisplayed();
    }

    public boolean isFacultyDisplayed() {
        return facultyLink.isDisplayed();
    }

    public boolean isApplyHereDisplayed() {
        return applyHereLink.isDisplayed();
    }

    public boolean isVisitUsDisplayed() {
        return visitUsLink.isDisplayed();
    }

    public VisitUsPage openVisitUsFromDept() {
        visitUsLink.click();
        return new VisitUsPage(driver);
    }
}
