package pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class SpentTimeFormPage extends BasePage {

    @FindBy(xpath = "//input[@id='time_entry_issue_id']")
    WebElement txtIssueId;

    @FindBy(xpath = "//select[@id='time_entry_user_id']")
    WebElement dropdownUser;

    @FindBy(xpath = "//input[@id='time_entry_hours']")
    WebElement txtHours;

    @FindBy(xpath = "//input[@id='time_entry_comments']")
    WebElement txtComment;

    @FindBy(xpath = "//select[@id='time_entry_activity_id']")
    WebElement dropdownActivity;

    @FindBy(xpath = "//input[@placeholder='Add Tags']")
    WebElement txtTagField;

    @FindBy(xpath = "//input[@name='commit']")
    WebElement btnCreate;

    public SpentTimeFormPage(WebDriver driver) {
        super(driver);
    }

    public void setTxtIssueId(int id) {
        this.txtIssueId.sendKeys(Integer.toString(id));
    }

    public void selectUser(String user) {
        Select select = new Select(this.dropdownUser);
        select.selectByVisibleText(user);
    }

    public void setTxtHours(float hours) {
        this.txtHours.sendKeys(Float.toString(hours));
    }

    public void setTxtComment(String comment) {
        this.txtComment.sendKeys(comment);
    }

    public void selectActivity(String activity) {
        Select select = new Select(this.dropdownActivity);
        select.selectByVisibleText(activity);
    }

    public void setTxtTagField(String tag) {
        this.txtTagField.sendKeys(tag);
    }


    public void clickOnEnterBtn() {
        new Actions(driver).sendKeys(Keys.ENTER).click();
    }

    public void clickOnCreateBtn() {
        this.btnCreate.click();
    }

    public boolean isTagFieldDisplayed() {
        try {
            return this.txtTagField.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public List<String> getCreatedTags() {
        java.util.List<WebElement> listOfCreatedTags = driver.findElements(By.xpath("//ul[@class='tagit ui-widget ui-widget-content ui-corner-all']//span[@class='tagit-label']"));
        List<java.lang.String> tags = new ArrayList<>();
        for (WebElement tag : listOfCreatedTags) {
            tags.add(tag.getText());
        }
        return tags;
    }

}
