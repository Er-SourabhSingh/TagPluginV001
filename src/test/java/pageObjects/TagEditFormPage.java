package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class TagEditFormPage extends BasePage {

    @FindBy(xpath = "//input[@id='tag_name']")
    WebElement txtEditTag;

    @FindBy(xpath = "//a[normalize-space()='Cancel']")
    WebElement lnkCancel;

    @FindBy(xpath = "//input[@name='commit']")
    WebElement btnSave;


    public TagEditFormPage(WebDriver driver) {
        super(driver);
    }

    public void setTxtEditTag(String tagName) {
        this.txtEditTag.clear();
        this.txtEditTag.sendKeys(tagName);
    }

    public void clickOnCancel() {
        this.lnkCancel.click();
    }

    public void clickOnSave() {
        this.btnSave.click();
    }
}
