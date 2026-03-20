package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.ArrayList;
import java.util.List;

public class RolesAndPermissionsPage extends BasePage {

    @FindBy(xpath = "//a[@class='icon icon-add']")
    WebElement btnCreateRole;

    @FindBy(xpath = "//div[@id='flash_notice']")
    WebElement successMsg;

    public RolesAndPermissionsPage(WebDriver driver) {
        super(driver);
    }

    public void clickCreateRoleBtn() {
        this.btnCreateRole.click();
    }

    public String getSuccessMsg() {
        return this.successMsg.getText();
    }

    public List<String> getRoleList() {
        driver.navigate().refresh();
        List<WebElement> roleList = driver.findElements(By.xpath("//table[@class='list roles']//tbody//td[@class='name']//a"));
        List<String> roles = new ArrayList<>();
        for (WebElement r : roleList) {
            roles.add(r.getText());
        }
        return roles;
    }


}
