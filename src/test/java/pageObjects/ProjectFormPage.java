package pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ProjectFormPage extends BasePage {

    WebDriverWait wait;

    @FindBy(xpath = "//input[@id='project_name']")
    WebElement txtProjectName;

    @FindBy(xpath = "//input[@placeholder='Select or add tags']")
    WebElement txtTagsName;

    @FindBy(xpath = "//input[@name='commit']")
    WebElement btnCreate;

    @FindBy(xpath = "//form[contains(@id,'edit_project')]//input[@name='commit']")
    WebElement btnSaveProject;

    @FindBy(xpath = "//input[@name='continue']")
    WebElement btnCreateAndAddAnother;

    @FindBy(xpath = "//input[@id='project_enabled_module_names_issue_tracking']")
    WebElement checkBoxIssueTracking;

    @FindBy(xpath = "//input[@id='project_enabled_module_names_time_tracking']")
    WebElement checkBoxTimeTracking;

    @FindBy(xpath = "//ul[@class='tagit ui-widget ui-widget-content ui-corner-all']//span[@class='tagit-label']")
    List<WebElement> listOfCreatedTags;

    @FindBy(xpath = "//a[@id='tab-members']")
    WebElement tabMember;

    @FindBy(xpath = "//a[normalize-space()='New member']")
    WebElement btnNewMember;

    @FindBy(xpath = "//input[@id='member-add-submit']")
    WebElement btnAddMember;

    @FindBy(xpath = "//div[@id='tab-content-members']//p[@class='nodata'][normalize-space()='No data to display']")
    WebElement textNoDataDisplay;


    public ProjectFormPage(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    private By crossIconOfTag(String tagName) {
        return By.xpath("//li//span[text()='" + tagName + "']/following-sibling::a//span[1]");
    }

    private By checkBoxOfMemeber(String memberName) {
        return By.xpath("//label[text()='" + memberName + "']//input");
    }

    private By checkBoxOfRole(String roleName) {
        return By.xpath("//label[text()=' " + roleName + "']//input");
    }

    public void setTxtProjectName(String projectName) {
        this.txtProjectName.sendKeys(projectName);
    }

    public void setTxtTagsName(String tagName) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.txtTagsName);
        this.txtTagsName.sendKeys(tagName);
    }

    public void checkCheckBoxIssueTracking() {
        if (!this.checkBoxIssueTracking.isSelected())
            this.checkBoxIssueTracking.click();
    }

    public void checkCheckBoxTimeTracking() {
        if (!this.checkBoxTimeTracking.isSelected())
            this.checkBoxTimeTracking.click();
    }

    public void clickOnCreate() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.btnCreate);
        this.btnCreate.click();
    }

    public void clickOnCreateAndAddAnother() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.btnCreateAndAddAnother);
        this.btnCreateAndAddAnother.click();
    }

    public void removeTag(String tagName) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.txtTagsName);
       // WebElement crossIcon = driver.findElement(crossIconOfTag(tagName));
        WebElement crossIcon = wait.until(ExpectedConditions.elementToBeClickable(crossIconOfTag(tagName)));
        crossIcon.click();
    }


    public List<String> getCreatedTags() {
        List<String> tags = new ArrayList<>();
        for (WebElement tag : this.listOfCreatedTags) {
            tags.add(tag.getText());
        }
        return tags;
    }

    public void clickOnMemberTab() {
        this.tabMember.click();
    }

    public void clickOnNewMemberBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(this.btnNewMember)).click();
    }

    public void selectRole(String roleName) {
        WebElement input = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(checkBoxOfRole(roleName)));
        input.click();
    }

    public void selectMemeber(String userName) {
        WebElement input = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(checkBoxOfMemeber(userName)));
        input.click();
    }


    public void clickOnAddBtnOfMemeber() {
        this.btnAddMember.click();
    }

    public List<String> getMembersList() {
        driver.navigate().refresh();
        List<WebElement> listOfMembers = driver.findElements(By.xpath("//table[@class='list members']//td[1]//a"));
        List<String> listOfUsers = new ArrayList<>();
        if (listOfMembers.isEmpty()) {
            return listOfUsers;
        }

        for (WebElement user : listOfMembers) {
            listOfUsers.add(user.getText());
        }
        return listOfUsers;
    }

    public boolean isTagsInputFieldDisplayed() {
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.txtTagsName);
            return this.txtTagsName.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void clickOnProjectSaveBtn() {
        this.btnSaveProject.click();
    }


}
