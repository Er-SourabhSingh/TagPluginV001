package pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;


public class IssueDetailPage extends BasePage {
    private final WebDriverWait wait;
    @FindBy(xpath = "//span[contains(@class,'badge badge-status')]")
    WebElement issueStatus;
    @FindBy(xpath = "//div[@id='flash_notice']")
    WebElement successMessage;
    @FindBy(xpath = "//div[@id='errorExplanation']")
    WebElement btnEdit;
    @FindBy(xpath = "//a[@id='tag_click']")
    WebElement btnAddTag;
    @FindBy(xpath = "//div[@id='issue_tags']//input[@placeholder='Add Tags']")
    WebElement txtTag;
    @FindBy(xpath = "//input[@id='save_tag']")
    WebElement btnTagSave;
    @FindBy(xpath = "//input[@id='cancel_tag']")
    WebElement btnTagCancel;


    public IssueDetailPage(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    private By crossIconOfTag(String tagName) {
        return By.xpath("//div[@id='issue_tags']//li//span[text()='" + tagName + "']/following-sibling::a//span[1]");
    }

    public String getIssueStatus() {
        try {
            wait.until(ExpectedConditions.visibilityOf(issueStatus));
            return issueStatus.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getSuccessMessage() {
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", successMessage);

            wait.until(ExpectedConditions.visibilityOf(successMessage));
            System.out.println(successMessage.getText());
            return successMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }


    public void clickEditIssueBtn() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", this.btnEdit);
        this.btnEdit.click();
    }

    public boolean isAddTagBtnDisplayed() {
        try {
            return this.btnAddTag.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void clickOnAddTagBtn() {
        if (this.isAddTagBtnDisplayed()) {
            this.btnAddTag.click();
        }
    }

    public void setTag(String tagName) {
        this.txtTag.sendKeys(tagName);
    }

    public void clickOnTagSaveBtn() {
        wait.until(ExpectedConditions.elementToBeClickable(this.btnTagSave)).click();
    }

    public void clickOnTagCancelBtn() {
        this.btnTagCancel.click();
    }

    public List<String> getCreatedTags() {
        List<WebElement> listOfCreatedTags = driver.findElements(By.xpath("//span[@id='tag-form']//a"));
        new WebDriverWait(driver,Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfAllElements(listOfCreatedTags));
        List<String> tags = new ArrayList<>();
        for (WebElement tag : listOfCreatedTags) {
            tags.add(tag.getText());
        }
        return tags;
    }

    public void removeTag(String tagName) {
        wait.until(ExpectedConditions.elementToBeClickable(crossIconOfTag(tagName)));
        WebElement cross = driver.findElement(crossIconOfTag(tagName));
        cross.click();
    }


}

