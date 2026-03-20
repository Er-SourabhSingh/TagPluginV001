package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;


public class IssuePage extends BasePage {

    WebDriverWait wait;

    @FindBy(xpath = "//select[@id='add_filter_select']")
    WebElement dropdownAddFiler;

    @FindBy(xpath = "//select[contains(@name,'v[tags][]')]")
    WebElement dropdownTag;

    @FindBy(xpath = "//legend[normalize-space()='Options']")
    WebElement expapand_colapsed_options;

    @FindBy(xpath = "//input[@id='cb_tags']")
    WebElement checkboxTag;

    @FindBy(xpath = "//select[@id='available_c']")
    WebElement availableColumn;

    @FindBy(xpath = "//input[@value='→']")
    WebElement moveBtnToSelectedCol;

    @FindBy(xpath = "//a[normalize-space()='Apply']")
    WebElement btnApply;

    @FindBy(xpath = "//a[@class='icon icon-reload']")
    WebElement btnClear;

    @FindBy(xpath = "//a[@class='icon icon-add new-issue']")
    WebElement btnAddNewIssue;

    @FindBy(xpath = "//tr//td[@class='subject']//a")
    List<WebElement> subjectColumn;

    public IssuePage(WebDriver driver) {
        super(driver);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickNewIssueBtn() {
        this.btnAddNewIssue.click();
    }

    public void selectFilter(String filterName) {
        Select select = new Select(dropdownAddFiler);
        select.selectByVisibleText(filterName);
    }


    public void selectOperatorAndAuthor(String operator, String authorName) {
        // Select the operator (either "is" or "is not")
        WebElement operatorDropdown = driver.findElement(By.id("operators_author_id"));
        Select operatorSelect = new Select(operatorDropdown);

        // Determine the operator value and select it
        if (operator.equalsIgnoreCase("is")) {
            operatorSelect.selectByValue("="); // "is"
        } else if (operator.equalsIgnoreCase("is not")) {
            operatorSelect.selectByValue("!"); // "is not"
        } else {
            System.out.println("Invalid operator provided.");
            return;
        }

        // Select the author name from the value dropdown
        WebElement authorDropdown = driver.findElement(By.id("values_author_id_1"));
        Select authorSelect = new Select(authorDropdown);
        if (authorName.equalsIgnoreCase("me")) {
            authorSelect.selectByValue("me"); // Select << me >> option
        } else {
            // Select other author names from the list
            authorSelect.selectByVisibleText(authorName); // Select the given author name
        }
    }

    public List<String> getIssueTagOptions() {
        List<String> tagOption = new ArrayList<>();

        if (this.dropdownTag != null) {
            Select select = new Select(this.dropdownTag);
            List<WebElement> options = select.getOptions();
            for (WebElement op : options) {
                String text = op.getText().trim();
                tagOption.add(text);
            }
        }
        return tagOption;
    }

    public void selectTags(String[] tagName) throws Exception {
        Select select = new Select(dropdownTag);
        WebElement expandTag = driver.findElement(By.xpath("//tr[@id='tr_tags']//td[@class='values']//span[@class='toggle-multiselect icon-only icon-toggle-plus']"));
        if (tagName.length > 1) {
            expandTag.click();
        }

        for (String tag : tagName) {
            select.selectByVisibleText(tag);
        }
    }


    public void clickOnExpandColpasedOption() {
        this.expapand_colapsed_options.click();
    }


    public void clickApply() {
        this.btnApply.click();
    }

    public void clickClear() {
        this.btnClear.click();
    }

    public List<String> getSubjectList() {
        List<String> listofSubject = new ArrayList<>();
        try {
            for (WebElement subject : this.subjectColumn) {
                listofSubject.add(subject.getText());
            }
            return listofSubject;
        } catch (NoSuchElementException e) {
            return listofSubject;
        }
    }

}
