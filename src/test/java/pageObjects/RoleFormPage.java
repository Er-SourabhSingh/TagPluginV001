package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class RoleFormPage extends BasePage {

    @FindBy(xpath = "//input[@id='role_name']")
    WebElement txtRoleName;

    @FindBy(xpath = "//select[@id='copy_workflow_from']")
    WebElement dropDownCopyWorkflow;

    @FindBy(xpath = "//fieldset[@id='module_project']//a")
    WebElement rightBtnProject;

    @FindBy(xpath = "//input[@id='role_permissions_manage_project_tags']")
    WebElement checkBoxManageProjectTags;

    @FindBy(xpath = "//fieldset[@id='module_issue_tracking']//a")
    WebElement rightBtnIssueTracking;

    @FindBy(xpath = "//input[@id='role_permissions_manage_issues_tags']")
    WebElement checkBoxManageIssueTags;

    @FindBy(xpath = "//fieldset[@id='module_time_tracking']//a")
    WebElement rightBtnTimeTracking;

    @FindBy(xpath = "//input[@id='role_permissions_manage_time_entries_tags']")
    WebElement checkBoxManageTimeTags;

    @FindBy(xpath = "//b[normalize-space()='All trackers']/preceding-sibling::a")
    WebElement rightBtnTracker;

    @FindBy(xpath = "//input[@name='commit']")
    WebElement btnCreate;


    public RoleFormPage(WebDriver driver) {
        super(driver);
    }

    public void setTxtRoleName(String roleName) {
        this.txtRoleName.sendKeys(roleName);
    }

    public void selectAnonymousWorkflow() {
        Select select = new Select(this.dropDownCopyWorkflow);
        select.selectByVisibleText("Anonymous");
    }

    public void clickOnRightBtnOfProjectField() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.xpath("//fieldset[1]")));
        this.rightBtnProject.click();
    }

    public void checkManageProjectTags() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.checkBoxManageProjectTags);
        if (!this.checkBoxManageProjectTags.isSelected())
            this.checkBoxManageProjectTags.click();
    }

    public void uncheckManageProjectTags() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.checkBoxManageProjectTags);
        if (this.checkBoxManageProjectTags.isSelected())
            this.checkBoxManageProjectTags.click();
    }


    public void clickOnRightBtnOfIssueTrackingField() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.xpath("//fieldset[@id='module_issue_tracking']")));
        this.rightBtnIssueTracking.click();
    }

    public void checkManageIssueTags() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.checkBoxManageIssueTags);
        if (!this.checkBoxManageIssueTags.isSelected())
            this.checkBoxManageIssueTags.click();
    }

    public void uncheckManageIssueTags() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.checkBoxManageIssueTags);
        if (this.checkBoxManageIssueTags.isSelected())
            this.checkBoxManageIssueTags.click();
    }

    public void clickOnRightBtnOfTimeTrackingField() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", driver.findElement(By.xpath("//fieldset[@id='module_time_tracking']")));
        this.rightBtnTimeTracking.click();
    }

    public void checkManageTimeTags() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.checkBoxManageTimeTags);
        if (!this.checkBoxManageTimeTags.isSelected())
            this.checkBoxManageTimeTags.click();
    }

    public void uncheckManageTimeTags() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.checkBoxManageTimeTags);
        if (this.checkBoxManageTimeTags.isSelected())
            this.checkBoxManageTimeTags.click();
    }

    public void clickOnRightBtnTracker() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.rightBtnTracker);
        this.rightBtnTracker.click();
    }

    public void clickOnCreateBtn() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.btnCreate);
        this.btnCreate.click();
    }


}
