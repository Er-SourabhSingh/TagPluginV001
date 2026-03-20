package pageObjects;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UserFormPage extends BasePage {

    @FindBy(xpath = "//input[@id='user_login']")
    WebElement txtUserLoginName;

    @FindBy(xpath = "//input[@id='user_firstname']")
    WebElement txtUserFirstName;

    @FindBy(xpath = "//input[@id='user_lastname']")
    WebElement txtUserLastName;

    @FindBy(xpath = "//input[@id='user_mail']")
    WebElement txtUserEmail;

    @FindBy(xpath = "//input[@id='user_password']")
    WebElement txtUserPassword;

    @FindBy(xpath = "//input[@id='user_password_confirmation']")
    WebElement txtConfirmationPassword;

    @FindBy(xpath = "//input[@name='commit']")
    WebElement btnCreate;

    @FindBy(xpath = "//h2[1]//a[1]")
    WebElement lnkUsersPage;

    @FindBy(xpath = "//div[@id='flash_notice']")
    WebElement successMsg;


    public UserFormPage(WebDriver driver) {
        super(driver);
    }

    public void setTxtUserLoginName(String txtUserLoginName) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.txtUserLoginName);
        this.txtUserLoginName.sendKeys(txtUserLoginName);
    }

    public void setTxtUserFirstName(String txtUserFirstName) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.txtUserFirstName);
        this.txtUserFirstName.sendKeys(txtUserFirstName);
    }

    public void setTxtUserLastName(String txtUserLastName) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.txtUserLastName);
        this.txtUserLastName.sendKeys(txtUserLastName);
    }

    public void setTxtUserEmail(String txtUserEmail) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.txtUserEmail);
        this.txtUserEmail.clear();
        this.txtUserEmail.sendKeys(txtUserEmail);
    }

    public void setTxtUserPassword(String txtUserPassword) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.txtUserPassword);
        this.txtUserPassword.clear();
        this.txtUserPassword.sendKeys(txtUserPassword);
    }

    public void setTxtConfirmationPassword(String txtConfirmationPassword) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.txtConfirmationPassword);
        this.txtConfirmationPassword.sendKeys(txtConfirmationPassword);
    }

    public void clickOnCreate() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.btnCreate);
        this.btnCreate.click();
    }

    public void clickOnUsersPage() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.lnkUsersPage);
        this.lnkUsersPage.click();
    }

    public String getSuccessMessage() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.successMsg);
        return this.successMsg.getText();
    }
}
