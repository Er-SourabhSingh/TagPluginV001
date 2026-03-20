package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdministrationPage extends BasePage {

    @FindBy(xpath = "//a[@class='icon icon-projects projects']")
    WebElement lnkProject;

    @FindBy(xpath = "//a[@class='icon icon-user users']")
    WebElement lnkUsers;

    @FindBy(xpath = "//a[@class='icon icon-roles roles']")
    WebElement lnkRolesAndPermission;

    @FindBy(xpath = "//a[@class='icon icon-plugins plugins']")
    WebElement lnkPlugins;

    public AdministrationPage(WebDriver driver) {
        super(driver);
    }

    public void clickOnProjects() {
        this.lnkProject.click();
    }

    public void clickOnUsers() {
        this.lnkUsers.click();
    }

    public void clickOnRolesAndPermissions() {
        this.lnkRolesAndPermission.click();
    }

    public void clickOnPlugins() {
        this.lnkPlugins.click();
    }
}
