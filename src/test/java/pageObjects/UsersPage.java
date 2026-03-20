package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.List;

public class UsersPage extends BasePage {
    @FindBy(xpath = "//a[@class='icon icon-add']")
    WebElement btnNewUser;

    @FindBy(xpath = "//input[@id='name']")
    WebElement searchUser;

    @FindBy(xpath = "//input[@value='Apply']")
    WebElement btnApply;

    @FindBy(xpath = "//a[@class='icon icon-reload']")
    WebElement btnClear;

    public UsersPage(WebDriver driver) {
        super(driver);
    }

    public void clickOnAddUserBtn() {
        this.btnNewUser.click();
    }

    public void setSearchUser(String userName) {
        this.searchUser.sendKeys(userName);
    }

    public void clickOnApplyBtn() {
        this.btnApply.click();
    }

    public void clickOnClearBtn() {
        this.btnClear.click();
    }


    public List<String> getUserList() {
        driver.navigate().refresh();
        List<WebElement> listUsers = driver.findElements(By.xpath("//table[@class='list users']//tr[@class='user active']//td[@class='username']//a"));
        List<String> users = new ArrayList<>();
        for (WebElement u : listUsers) {
            users.add(u.getText());
        }
        return users;
    }
}
