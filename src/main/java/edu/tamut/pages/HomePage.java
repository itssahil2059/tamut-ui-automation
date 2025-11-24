package edu.tamut.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {

    private static final String URL = "https://tamut.edu";

    @FindBy(id = "searchBox")
    private WebElement searchBox;

    @FindBy(linkText = "Visit Us")
    private WebElement visitUsLink;

    @FindBy(linkText = "Academics")
    private WebElement academicsMenu;

    @FindBy(linkText = "Alumni & Friends")
    private WebElement alumniMenu;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    // Open main tamut.edu page
    public void open() {
        driver.get(URL);
    }

    // Used by SearchTest and WomenSearchTest
    public void search(String keyword) {
        searchBox.clear();
        searchBox.sendKeys(keyword + "\n");
    }

    // Test Case 1 – go to Visit Us page from the top nav
    public VisitUsPage openVisitUsFromAbout() {
        // On the current site, “Visit Us” is a top-level link, so just click it
        waitForVisible(By.linkText("Visit Us"));
        visitUsLink.click();
        return new VisitUsPage(driver);
    }

    // Test Case 3 – Academics -> Academic Programs page
    // (we STOP at Academic Programs, we do NOT click “Computer Science” tile)
    public void openComputerScienceFromAcademics() {
        // 1) Click Academics in the top navigation
        academicsMenu.click();

        // 2) Click "Academic Programs" in the dropdown
        WebElement academicPrograms = wait.until(
                ExpectedConditions.elementToBeClickable(By.linkText("Academic Programs"))
        );
        academicPrograms.click();

        // 3) Wait for the Academic Programs page to load
        wait.until(ExpectedConditions.titleContains("Academic Programs"));
    }

    // Test Cases 4 & 5 – Alumni & Friends menu
    public AlumniPage openAlumniPageFromMenu() {
        alumniMenu.click();
        return new AlumniPage(driver);
    }
}
