package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PluginsPage extends BasePage {
    @FindBy(xpath = "//span[text()='Redmineflux Tags plugin']")
    WebElement tagTitle;

    @FindBy(xpath = "//span[contains(.,'Redmineflux Tags plugin')]/following-sibling::span[@class='description']")
    WebElement tagDescription;

    @FindBy(xpath = "//span[contains(.,'Redmineflux Tags plugin')]/following-sibling::span[@class='url']//a")
    WebElement tagKnowledgeBaseUrl;

    @FindBy(xpath = "//tr[@id='plugin-flux_tags']//a[normalize-space()='Redmineflux - Powered by Zehntech Technologies Inc']")
    WebElement tagAuthorUrl;

    @FindBy(xpath = "//tr[@id='plugin-flux_tags']//td[@class='version']//span")
    WebElement tagVersion;

    @FindBy(xpath = "//tr[@id='plugin-flux_tags']//td//a[normalize-space()='Configure']")
    WebElement btnTagConfigure;


    public PluginsPage(WebDriver driver) {
        super(driver);
    }

    public String getTagPluginTitle() {
        return this.tagTitle.getText();
    }

    public String getTagPluginDescription() {
        return this.tagDescription.getText();
    }

    public void clickOnKnowledgeBaseUrl() {
        this.tagKnowledgeBaseUrl.click();
    }

    public void clickOnAuthorUrl() {
        this.tagAuthorUrl.click();
    }

    public String getVersionName() {
        return this.tagVersion.getText();
    }

    public boolean isConfigureBtnPresent() {
        return this.btnTagConfigure.isDisplayed();
    }

    public void clickOnConfigureOfTagPlugin() {
        this.btnTagConfigure.click();
    }

}
