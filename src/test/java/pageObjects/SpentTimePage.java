package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;

public class SpentTimePage extends BasePage {
    @FindBy(xpath = "//a[@class='icon icon-time-add']")
    WebElement addLogTimeBtn;

    @FindBy(xpath = "//select[@id='add_filter_select']")
    WebElement dropdownAddFilter;

    @FindBy(xpath = "//select[contains(@name,'v[tags][]')]")
    WebElement dropdownTag;

    @FindBy(xpath = "//legend[normalize-space()='Options']")
    WebElement expapand_colapsed_options;

    @FindBy(xpath = "//input[@id='cb_tags']")
    WebElement checkboxTag;

    @FindBy(xpath = "//select[@id='available_c']")
    WebElement availableColumn;

    @FindBy(xpath = "//input[@value='→']")
    WebElement moveBtnToSlectedCol;

    @FindBy(xpath = "//a[@class='icon icon-checked']")
    WebElement btnApply;

    @FindBy(xpath = "//a[@class='icon icon-reload']")
    WebElement btnClear;


    public SpentTimePage(WebDriver driver) {
        super(driver);
    }

    private By xpathTimeTagsofRow(String projectName) {
        return By.xpath("//tr//td[contains(.,'" + projectName + "')]/following-sibling::td[@class='tags']//span//a");
    }

    public void clickOnAddLogTimeBtn() {
        this.addLogTimeBtn.click();
    }

    public void selectFilter(String filterName) {
        try {
            Select select = new Select(this.dropdownAddFilter);
            boolean isAlreadySelected = select.getFirstSelectedOption().getText().equals(filterName);

            if (!isAlreadySelected) {
                select.selectByVisibleText(filterName);
            }
        } catch (Exception e) {
            return;
        }
    }

    public void selectTags(String tagName[]) throws Exception {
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

    public void selectTagsColumn() {
        Select option = new Select(this.availableColumn);
        option.selectByVisibleText("Tags");
    }

    public void clickOnAddColoumBtn() {
        this.moveBtnToSlectedCol.click();
    }

    public void clickOnApplyBtn() {
        this.btnApply.click();
    }

    public void clickOnClear() {
        this.btnClear.click();
    }

    public void clickOnCheckboxOfTag() {
        this.checkboxTag.click();
    }

    public List<String> getTagListFromFirstRowTimeEntry() {
        List<WebElement> list = driver.findElements(By.xpath("//tr[1]//td[@class='tags']//a"));

        List<String> tags = new ArrayList<>();

        for (WebElement el : list) {
            tags.add(el.getText());
        }
        return tags;
    }

    public List<String> getTimeTagOptions() {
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


}
