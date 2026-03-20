package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AdminProjectsPage extends BasePage {

    @FindBy(xpath = "//input[@id='name']")
    WebElement txtSearchProject;

    @FindBy(xpath = "//input[@value='Apply']")
    WebElement tbnApply;

    @FindBy(xpath = "//input[@id='confirm']")
    WebElement txtConfirmField;

    @FindBy(xpath = "//input[@name='commit']")
    WebElement btnConfirmDelete;


    public AdminProjectsPage(WebDriver driver) {
        super(driver);
    }

    private By getDeleteBtnXpath(String pName) {
        return By.xpath("//tbody//tr//td//span[contains(.,'" + pName + "')]/ancestor::tr//td[4]//a[text()='Delete']");
    }

    public void clickOnDeleteIconOnProjectList(String pName) {
        this.searchProjectByName(pName);
        this.clickOnApply();
        WebElement btnDelete = driver.findElement(getDeleteBtnXpath(pName));
        btnDelete.click();
    }

    private void searchProjectByName(String pName) {
        this.txtSearchProject.sendKeys(pName);
    }

    private void clickOnApply() {
        this.tbnApply.click();
    }


    private void setTxtConfirmField() {
        WebElement warningText = driver.findElement(By.xpath("//div[@class='warning']//p[3]"));
        String text = warningText.getText();
        String identifier = text.substring(text.indexOf("(") + 1, text.indexOf(")"));
        this.txtConfirmField.sendKeys(identifier);
    }

    public void clickOnConfirmDeleteBTn() {
        this.setTxtConfirmField();
        this.btnConfirmDelete.click();
    }
}
