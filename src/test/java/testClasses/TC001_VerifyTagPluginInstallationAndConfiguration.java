package testClasses;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageObjects.*;
import testBase.BaseClass;

import java.time.Duration;

public class TC001_VerifyTagPluginInstallationAndConfiguration extends BaseClass {

    @BeforeClass
    public void loginAsAdminGoToPluginsPage() {
        LoginPage loginPage = new LoginPage(driver);
        HeaderPage headerPage = new HeaderPage(driver);
        AdministrationPage administrationPage = new AdministrationPage(driver);
        try {
            logger.info("login as admin go to administration -> users list page");
            loginPage.setTxtUserName(properties.getProperty("adminUser"));
            loginPage.setTxtUserPassword(properties.getProperty("adminPassword"));
            loginPage.clickBtnLogin();
            headerPage.clickOnAdministrator();
            administrationPage.clickOnPlugins();
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 1, groups = {"Sanity", "Master", "Regression"})
    public void verifyNameAndDescriptionofTagPlugin() {
        logger.info("TC001.1: Verify the TagPlugin is installed");
        PluginsPage pluginsPage = new PluginsPage(driver);
        try {
            Assert.assertEquals(pluginsPage.getTagPluginTitle(), "Redmineflux Tags plugin");
            Assert.assertEquals(pluginsPage.getTagPluginDescription(), "Streamline project management tasks using Redmineflux Tag Plugin for categorize and retrieve information efficiently with tags.");
            logger.info("Pass: Title and Description of Tag plugin is Same");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 2, groups = {"Master", "Regression"}, dependsOnMethods = "verifyNameAndDescriptionofTagPlugin")
    public void verifyLinksOfTagPlugin() {
        PluginsPage pluginsPage = new PluginsPage(driver);
        logger.info("TC001.2: Verify Urls of knowledge base page and Author page of Tag plugin");
        try {
            verifyNewTabURL(() -> pluginsPage.clickOnKnowledgeBaseUrl(),
                    "https://www.redmineflux.com/knowledge-base/plugins/tag-plugin/",
                    "Knowledge Base page URL mismatch!");
            logger.info("Pass: Successfully navigated to the Tag Knowledge Base page.");

            verifyNewTabURL(() -> pluginsPage.clickOnAuthorUrl(),
                    "https://www.redmineflux.com/",
                    "Tag Author's page URL mismatch!");

            logger.info("Pass: Successfully navigated to the Tag Author's page.");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 3, groups = {"Master", "Regression"}, dependsOnMethods = "verifyNameAndDescriptionofTagPlugin")
    public void verifyVersionOfTagPlugin() {
        PluginsPage pluginsPage = new PluginsPage(driver);
        logger.info("TC001.3: Verify Tag plugins Version (1.0.3)");
        try {
            Assert.assertEquals(pluginsPage.getVersionName(), "1.0.3");
            logger.info("Pass: Tag plugins Version is (1.0.3)");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 4, groups = {"Master", "Regression"}, dependsOnMethods = "verifyNameAndDescriptionofTagPlugin")
    public void verifyConifureBtnIsPresent() {
        PluginsPage pluginsPage = new PluginsPage(driver);
        logger.info("TC001.4: Verify Tag plugins Configuration Avaiable");
        try {
            Assert.assertTrue(pluginsPage.isConfigureBtnPresent());
            logger.info("Pass: Tag plugins Configuration Avaiable");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 5, groups = {"Master", "Regression"}, dependsOnMethods = "verifyNameAndDescriptionofTagPlugin")
    public void verifyConfigurationTabsOfTagPlugin() {
        PluginsPage pluginsPage = new PluginsPage(driver);
        TagConfigurationPage tagConfigurationPage = new TagConfigurationPage(driver);
        logger.info("TC001.5: Verify that after clicking the 'Configure' button, the admin is redirected to the Tag Plugin Configuration page.");
        try {
            pluginsPage.clickOnConfigureOfTagPlugin();
            Assert.assertEquals(tagConfigurationPage.getTagsPluginHeadingText(), "Plugins » Redmineflux Tags plugin");
            logger.info("Pass: the admin is redirected to the Tag Plugin Configuration page Successfully after clicking on configuration");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }


    private void verifyNewTabURL(Runnable clickAction, String expectedURL, String errorMessage) throws Exception {
        String originalTab = driver.getWindowHandle();
        clickAction.run(); // Clicks the given link
        switchToNewTab(originalTab);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.not(ExpectedConditions.urlToBe("about:blank")));//firefox
        Assert.assertEquals(driver.getCurrentUrl(), expectedURL, errorMessage);
        driver.close();
        driver.switchTo().window(originalTab);
    }

    public void switchToNewTab(String originalWindow) {

        for (String handle : driver.getWindowHandles()) {
            if (!handle.equals(originalWindow)) {
                driver.switchTo().window(handle);
                return;
            }
        }
    }

    @AfterClass
    public void logOut(){
        HeaderPage headerPage = new HeaderPage(driver);

        try {

            headerPage.clickOnLogout();
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

}
