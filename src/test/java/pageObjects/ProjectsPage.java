package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class ProjectsPage extends BasePage {
    @FindBy(xpath = "//a[@class='icon icon-add']")
    WebElement btnAddProject;

    @FindBy(xpath = "//select[@id='add_filter_select']")
    WebElement dropdownAddFilter;

    @FindBy(xpath = "//select[contains(@name,'v[tags][]')]")
    WebElement dropdownTag;

    @FindBy(xpath = "//legend[normalize-space()='Options']")
    WebElement expapand_colapsed_options;

    @FindBy(xpath = "//input[@id='cb_tags']")
    WebElement checkboxTag;

    @FindBy(xpath = "//input[@id='display_type_list']")
    WebElement radioBtnList;

    @FindBy(xpath = "//select[@id='available_c']")
    WebElement availableColumn;

    @FindBy(xpath = "//input[@value='→']")
    WebElement moveBtnToSlectedCol;

    @FindBy(xpath = "//a[@class='icon icon-checked']")
    WebElement btnApply;

    @FindBy(xpath = "//a[@class='icon icon-reload']")
    WebElement btnClear;


    @FindBy(xpath = "//select[@id='values_id_1']")
    WebElement dropdownProject;

    public ProjectsPage(WebDriver driver) {
        super(driver);
    }

    private By projectLinkName(String projectName) {
        return By.xpath("//a[contains(text(),'" + projectName + "')]");
    }

    private By projectTags(String projectName) {
        return By.xpath("//tr//td[contains(.,'" + projectName + "')]/following-sibling::td[@class='tags']//span//a");
    }

    public void clickOnAddProjectBtn() {
        this.btnAddProject.click();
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

    public void clickOnListRadioBtn() {
        this.radioBtnList.click();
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

    public List<String> getProjectsName() {

        List<String> projectNames = new ArrayList<>();
        try {
            List<WebElement> projectList = driver.findElements(By.xpath("//div//li//a[@class='project root leaf public']"));
            for (WebElement project : projectList) {
                projectNames.add(project.getText());
            }
            return projectNames;
        } catch (Exception e) {
            return projectNames;
        }
    }

    public void clickOnCheckboxOfTag() {
        this.checkboxTag.click();
    }

    public List<String> getProjectTags(String projectName) {
        List<WebElement> tagElements = driver.findElements(projectTags(projectName));
        List<String> tags = new ArrayList<>();
        for (WebElement tagElement : tagElements) {
            tags.add(tagElement.getText());
        }
        return tags;
    }

    public List<String> getProjectNameOptions() {
        List<String> projectOption = new ArrayList<>();

        if (this.dropdownProject != null) {
            Select select = new Select(this.dropdownProject);
            List<WebElement> options = select.getOptions();

            for (WebElement op : options) {
                String text = op.getText().trim();
                projectOption.add(text);
            }
        }
        return projectOption;
    }

    public List<String> getProjectTagOptions() {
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

    public void selectProject(String projectName) throws Exception {
        Select select = new Select(this.dropdownProject);
        select.selectByVisibleText(projectName);
    }

    public void clickOnProjectName(String projectName) {
        WebElement projectlnk = driver.findElement(projectLinkName(projectName));
        projectlnk.click();
    }


}
