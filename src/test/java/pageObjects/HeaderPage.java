package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HeaderPage extends BasePage {
    @FindBy(xpath = "//a[@class='administration']")
    WebElement lnkAdministration;

    @FindBy(xpath = "//div[@id='top-menu']//a[normalize-space()='Projects']")
    WebElement lnkProjects;

    @FindBy(xpath = "//a[@class='logout']")
    WebElement lnkLogout;

    @FindBy(xpath = "//a[@class='issues' or @class='issues selected']")
    WebElement lnkIssues;

    @FindBy(xpath = "//a[@class='settings']")
    WebElement lnkProjectsSetting;

    @FindBy(xpath = "//a[@class='time-entries']")
    WebElement lnkSpentTime;


    public HeaderPage(WebDriver driver) {
        super(driver);
    }

    public void clickOnProjects() {
        this.lnkProjects.click();
    }

    public void clickOnIssues() {
        this.lnkIssues.click();
    }

    public void clickOnSpentTime() {
        this.lnkSpentTime.click();
    }

    public void clickOnAdministrator() {
        this.lnkAdministration.click();
    }

    public void clickOnLogout() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.lnkLogout);
        this.lnkLogout.click();
    }

    public void clickOnProjectSetting() {
        this.lnkProjectsSetting.click();
    }


}
