package pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class IssueFormPage extends BasePage {
    @FindBy(xpath = "//select[@id='issue_tracker_id']")
    WebElement dropdownTracker;
    @FindBy(xpath = "//input[@id='issue_subject']")
    WebElement txtSubject;
    @FindBy(xpath = "//div[@id='all_attributes']//input[@placeholder='Add Tags']")
    WebElement txtTag;
    @FindBy(xpath = "//input[@name='commit']")
    WebElement btnCreate;

    public IssueFormPage(WebDriver driver) {
        super(driver);
    }

    private By crossIconOfTag(String tagName) {
        return By.xpath("//div[@id='all_attributes']//li//span[text()='" + tagName + "']/following-sibling::a//span[1]");
    }

    public void selectTracker(String trackerName) {
        Select select = new Select(dropdownTracker);
        select.selectByVisibleText(trackerName);
    }

    public void setTxtSubject(String subject) {
        this.txtSubject.sendKeys(subject);
    }

    public boolean isTagFieldDisplayed() {
        try {
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
            return this.txtTag.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    public void clickOnCreateBtn() {
        this.btnCreate.click();
    }

    public void setTxtTag(String tagName) {
        this.txtTag.sendKeys(tagName);
    }


    public List<String> getCreatedTags() {
        List<WebElement> listOfCreatedTags = driver.findElements(By.xpath("//div[@id='all_attributes']//ul//span[@class='tagit-label']"));
        new WebDriverWait(driver, Duration.ofSeconds(10)).until(ExpectedConditions.visibilityOfAllElements(listOfCreatedTags));
        List<String> tags = new ArrayList<>();
        for (WebElement tag : listOfCreatedTags) {
            tags.add(tag.getText());
        }
        return tags;
    }


}
