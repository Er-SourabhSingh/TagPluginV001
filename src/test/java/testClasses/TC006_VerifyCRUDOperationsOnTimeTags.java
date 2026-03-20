package testClasses;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageObjects.*;
import testBase.BaseClass;

import java.util.Arrays;
import java.util.List;

public class TC006_VerifyCRUDOperationsOnTimeTags extends BaseClass {

    String testProject = "Test Project For Time Tag Creating Tag";
    String[] timeTagArray1 = new String[]{"A Time", "B Time", "C Time", "D Time", "E Time"};

    @BeforeClass
    public void loginAsAdminAndCreateDummyProject() {
        logger.info("Starting: login as Admin And Create Dummy Project");
        LoginPage loginPage = new LoginPage(driver);
        HeaderPage headerPage = new HeaderPage(driver);
        ProjectsPage projectsPage = new ProjectsPage(driver);
        ProjectFormPage projectFormPage = new ProjectFormPage(driver);
        try {
            loginPage.setTxtUserName(properties.getProperty("adminUser"));
            loginPage.setTxtUserPassword(properties.getProperty("adminPassword"));
            loginPage.clickBtnLogin();

            headerPage.clickOnProjects();
            if (!projectsPage.getProjectsName().contains(this.testProject)) {
                logger.info("Creating dummy project: " + this.testProject);
                projectsPage.clickOnAddProjectBtn();
                projectFormPage.setTxtProjectName(this.testProject);
                projectFormPage.checkCheckBoxTimeTracking();//issue tracking must be enabled
                projectFormPage.clickOnCreate();
            }

        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 1, groups = {"Master", "Regression"})
    public void createTimeTagOnSpentTimeForm() {
        HeaderPage headerPage = new HeaderPage(driver);
        SpentTimePage spentTimePage = new SpentTimePage(driver);
        SpentTimeFormPage spentTimeFormPage = new SpentTimeFormPage(driver);
        logger.info("TC006.1: Verify that user can create tag on spent time form");
        try {
            logger.info("Step 1: Click on Spent time Module");
            headerPage.clickOnSpentTime();
            logger.info("Step 2: Click on add log time btn");
            spentTimePage.clickOnAddLogTimeBtn();
            logger.info("Step 3: Fill details");
            spentTimeFormPage.setTxtHours(2);
            spentTimeFormPage.selectActivity("Design");
            spentTimeFormPage.setTxtComment("Test");
            logger.info("Step 4: Add Tags");
            for (String tag : this.timeTagArray1) {
                spentTimeFormPage.setTxtTagField(tag);
                spentTimeFormPage.clickOnEnter();
            }
            Thread.sleep(3000);
            Assert.assertTrue(spentTimeFormPage.getCreatedTags().containsAll(Arrays.asList(this.timeTagArray1)));
            spentTimeFormPage.clickOnCreateBtn();
            logger.info("Pass: TC006.1: Verify that user can create tag on spent time form - ");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 2, groups = {"Master", "Regression"}, dependsOnMethods = "createTimeTagOnSpentTimeForm")
    public void readTagFromLatestTimeEntryFromTagColumn() {
        SpentTimePage spentTimePage = new SpentTimePage(driver);
        logger.info("TC006.2: Verify that created tags available on tags column in spent time table");
        try {
            logger.info("Step 1: Click on expand btn");
            spentTimePage.clickOnExpandColpasedOption();
            logger.info("Step 2: Select tag column from available column");
            spentTimePage.selectTagsColumn();
            logger.info("Step 3: Click on add column btn");
            spentTimePage.clickOnAddColoumBtn();
            logger.info("Step 4: Click on apply btn");
            spentTimePage.clickOnApplyBtn();

            Assert.assertTrue(spentTimePage.getTagListFromFirstRowTimeEntry().containsAll(Arrays.asList(timeTagArray1)));
            logger.info("Pass: TC006.2: Verify that created tags available on tags column in spent time table - successfully executed");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }


    @Test(priority = 3, groups = {"Master", "Regression"}, dependsOnMethods = {"createTimeTagOnSpentTimeForm"})
    public void readCreatedTimeTagOnTagConfigurations() {
        HeaderPage headerPage = new HeaderPage(driver);
        AdministrationPage administrationPage = new AdministrationPage(driver);
        PluginsPage pluginsPage = new PluginsPage(driver);
        TagConfigurationPage tagConfigurationPage = new TagConfigurationPage(driver);
        logger.info("TC006.3: Verify that created tags available on time tab of tag configuration page");
        try {
            logger.info("Step 1: Click on Administrator module");
            headerPage.clickOnAdministrator();
            logger.info("Step 2: Click on plugins");
            administrationPage.clickOnPlugins();
            logger.info("Step 3: Click on configure of tag plugin");
            pluginsPage.clickOnConfigureOfTagPlugin();
            logger.info("Step 4: Click on Time Entry Tab");
            tagConfigurationPage.clickOnTimeEntryTab();


            List<String> expected = Arrays.asList(timeTagArray1);
            Assert.assertTrue(tagConfigurationPage.getTagsListOfTimeEntryTab().containsAll(expected));
            logger.info("Pass: TC006.3: Verify that created tags available on time tab of tag configuration page - successfully executed");
            tagConfigurationPage.clickOnPageNumber("1");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }

    }

    @Test(priority = 4, groups = {"Master", "Regression"}, dependsOnMethods = "readCreatedTimeTagOnTagConfigurations")
    public void updateTimeTagNameOnAdministration() {
        TagConfigurationPage tagConfigurationPage = new TagConfigurationPage(driver);
        TagEditFormPage tagEditFormPage = new TagEditFormPage(driver);
        logger.info("TC006.4: Verify that admin user can update time tag");
        try {
            logger.info("Step 1: Click on edit icon of time tag");
            tagConfigurationPage.clickOnEditIconOfTimeTag("A Time");
            logger.info("Step 2: Set updated tag name");
            tagEditFormPage.setTxtEditTag("Updated Tag");
            logger.info("Step 3: Click on save btn");
            tagEditFormPage.clickOnSave();
            Assert.assertTrue(tagConfigurationPage.getMessage().contains("Successful update."));
            logger.info("Pass: TC006.4: Verify that admin user can update time tag - successfully executed");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 5, groups = {"Master", "Regression"}, dependsOnMethods = "readCreatedTimeTagOnTagConfigurations")
    public void deleteTimeTagFromTagConfiguration() {
        TagConfigurationPage configurationPage = new TagConfigurationPage(driver);
        logger.info("TC006.5: Verify that admin can delete time tag");
        try {
            logger.info("Step 1: Click On Time Entery Tab");
            configurationPage.clickOnTimeEntryTab();
            logger.info("Step 2: Click On Delete btn of tag");
            configurationPage.clickOnDeleteBtnTimeTag("D Time");
            logger.info("Step 3: Click On Confirm btn");
            configurationPage.clickOnConfirmDeleteBtn();
            Thread.sleep(3000);
            Assert.assertTrue(configurationPage.getMessage().equalsIgnoreCase("Tag deleted successfully"));
            logger.info("Pass: TC006.5: Verify that admin can delete time tag - successfully executted");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 6, groups = {"Master", "Regression"}, dependsOnMethods = {"deleteTimeTagFromTagConfiguration", "updateTimeTagNameOnAdministration"})
    public void verifyDeletedAndPreviousTagNotVisibleOnTimeEntryTab() {
        TagConfigurationPage configurationPage = new TagConfigurationPage(driver);
        logger.info("TC006.6: Verify delted tag not present on time entry tab");
        try {
            Assert.assertTrue(!configurationPage.getTagsListOfTimeEntryTab().contains("D Time") && !configurationPage.getTagsListOfTimeEntryTab().contains("A Time"));
            logger.info("Pass: TC006.6: Verify delted tag not present on time entry tab - successfully executed");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }


    @Test(priority = 7, groups = {"Master", "Regression"}, dependsOnMethods = "verifyDeletedAndPreviousTagNotVisibleOnTimeEntryTab")
    public void deletedTagNotPresentInFilterTagDropdown() {
        HeaderPage headerPage = new HeaderPage(driver);
        SpentTimePage spentTimePage = new SpentTimePage(driver);
        logger.info("TC006.7: Verify delted tag not present on tag filter");
        try {
            logger.info("Step 1: Click on project module");
            headerPage.clickOnProjects();
            logger.info("Step 2: Click on Spent Time module");
            headerPage.clickOnSpentTime();
            logger.info("Step 2: Add tag filter");
            spentTimePage.selectFilter("Tags");
            Assert.assertTrue(!spentTimePage.getTimeTagOptions().contains("D Issue"));
            logger.info("Pass: TC006.7: Verify delted tag not present on tag filter - successfully executed");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @AfterClass
    public void deleteProjectAndLogOut() {
        HeaderPage headerPage = new HeaderPage(driver);
        AdministrationPage administrationPage = new AdministrationPage(driver);
        AdminProjectsPage adminProjectsPage = new AdminProjectsPage(driver);
        try {
            headerPage.clickOnAdministrator();
            administrationPage.clickOnProjects();
            adminProjectsPage.clickOnDeleteIconOnProjectList(this.testProject);
            adminProjectsPage.clickOnConfirmDeleteBTn();
            headerPage.clickOnLogout();
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }
}
