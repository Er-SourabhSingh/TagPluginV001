package testClasses;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageObjects.*;
import testBase.BaseClass;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TC005_VerifyCRUDOperationsOnIssueTags extends BaseClass {
    String testProject = "Test Project For Issue Tag Creating Tag";
    String issueLink;
    String[] issueTagArray1 = new String[]{"A Issue", "B Issue", "C Issue", "D Issue", "E Issue"};
    String[] issueTagArray2 = new String[]{"F Issue", "G Issue", "H Issue", "I Issue", "J Issue"};
    List<String> updatedList = new ArrayList<>();

    @BeforeClass
    public void loginAsAdminAndCreateDummyProject() {
        LoginPage loginPage = new LoginPage(driver);
        HeaderPage headerPage = new HeaderPage(driver);
        ProjectsPage projectsPage = new ProjectsPage(driver);
        ProjectFormPage projectFormPage = new ProjectFormPage(driver);
        logger.info("Starting: login as Admin And Create Dummy Project");
        try {
            loginPage.setTxtUserName(properties.getProperty("adminUser"));
            loginPage.setTxtUserPassword(properties.getProperty("adminPassword"));
            loginPage.clickBtnLogin();

            headerPage.clickOnProjects();
            if (!projectsPage.getProjectsName().contains(this.testProject)) {
                logger.info("Creating dummy project: " + this.testProject);
                projectsPage.clickOnAddProjectBtn();
                projectFormPage.setTxtProjectName(this.testProject);
                projectFormPage.checkCheckBoxIssueTracking();//issue tracking must be enabled
                projectFormPage.clickOnCreate();
            }

        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 1)
    public void createIssueTagOnIssueForm() {
        HeaderPage headerPage = new HeaderPage(driver);
        IssuePage issueListPage = new IssuePage(driver);
        IssueFormPage issueFromPage = new IssueFormPage(driver);
        IssueDetailPage issueDetailPage = new IssueDetailPage(driver);
        logger.info("TC005.1: Verify that user can create tag on issue form");
        try {
            logger.info("Step 1: Navigate to Issues module");
            headerPage.clickOnIssues();
            logger.info("Step 2: Click on New Issue button");
            issueListPage.clickNewIssueBtn();
            logger.info("Step 3: Fill in Subject and Add Tags");
            issueFromPage.setTxtSubject("Test Tag");
            for (String tag : this.issueTagArray1) {
                issueFromPage.setTxtTag(tag);
                issueFromPage.clickOnEnter();
            }
            logger.info("Step 4: Verify that tags appear in the Tag Field");
            Assert.assertTrue(issueFromPage.getCreatedTags().containsAll(Arrays.asList(this.issueTagArray1)));
            logger.info("Step 5: Click Create and verify issue detail page tags");
            issueFromPage.clickOnCreateBtn();
            Assert.assertTrue(issueDetailPage.getCreatedTags().containsAll(Arrays.asList(this.issueTagArray1)));
            this.issueLink = driver.getCurrentUrl();
            logger.info("Pass: TC005.1: Verify that user can create tag on issue form - successfully executed");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 2, dependsOnMethods = "createIssueTagOnIssueForm")
    public void createIssueTagOnIssueDetailPage() {
        IssueDetailPage issueDetailPage = new IssueDetailPage(driver);
        logger.info("TC005.2: Verify that user can create tag on Issue detail page");
        try {
            logger.info("Step 1: On Issue detail page click on add tag button");
            issueDetailPage.clickOnAddTagBtn();
            logger.info("Step 2: Create tags");
            for (String tag : this.issueTagArray2) {
                issueDetailPage.setTag(tag);
                issueDetailPage.clickOnEnter();
            }
            logger.info("Step 3: Click on Save Btn of Tag");
            issueDetailPage.clickOnTagSaveBtn();
            Thread.sleep(3000);
            Assert.assertTrue(issueDetailPage.getCreatedTags().containsAll(Arrays.asList(this.issueTagArray2)));
            logger.info("TC005.2: Verify that user can create tag on Issue detail page - successfully executed");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 3, dependsOnMethods = {"createIssueTagOnIssueForm", "createIssueTagOnIssueDetailPage"})
    public void readCreatedIssueTagOnTagConfigurations() {
        HeaderPage headerPage = new HeaderPage(driver);
        AdministrationPage administrationPage = new AdministrationPage(driver);
        PluginsPage pluginsPage = new PluginsPage(driver);
        TagConfigurationPage tagConfigurationPage = new TagConfigurationPage(driver);
        logger.info("TC005.3: Verify that created issue tag visible on issue tab of tag configuration");
        try {
            logger.info("Step 1: Click on Administrator in header");
            headerPage.clickOnAdministrator();
            logger.info("Step 2: Click on plugins");
            administrationPage.clickOnPlugins();
            logger.info("Step 3: Click on cofigure of tag plugin");
            pluginsPage.clickOnConfigureOfTagPlugin();
            logger.info("Step 4: Click on Issue Tab");
            tagConfigurationPage.clickOnIssueTab();

            int newLength = this.issueTagArray1.length + this.issueTagArray2.length;
            String array[] = new String[newLength];
            System.arraycopy(this.issueTagArray1, 0, array, 0, this.issueTagArray1.length);
            System.arraycopy(this.issueTagArray2, 0, array, this.issueTagArray1.length, this.issueTagArray2.length);

            List<String> expected = Arrays.asList(array);
            Assert.assertTrue(tagConfigurationPage.getTagsListOfIssueTab().containsAll(expected));
            logger.info("Pass: TC005.3: Verify that created issue tag visible on issue tab of tag configuration - successfully executed");
            tagConfigurationPage.clickOnPageNumber("1");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }

    }

    @Test(priority = 4, groups = {"Master", "Regression"}, dependsOnMethods = "readCreatedIssueTagOnTagConfigurations")
    public void updateIssueTagNameOnAdministration() {
        TagConfigurationPage tagConfigurationPage = new TagConfigurationPage(driver);
        TagEditFormPage tagEditFormPage = new TagEditFormPage(driver);
        logger.info("TC005.4: Verify that admin can update Issue Tag name");
        try {
            logger.info("Step 1: Click on edit icon of issue tag");
            tagConfigurationPage.clickOnEditIconOfIssueTag("A Issue");
            logger.info("Step 2: Update name of issue tag");
            tagEditFormPage.setTxtEditTag("Updated Tag");
            logger.info("Step 3: Click on Save Button");
            tagEditFormPage.clickOnSave();
            Assert.assertTrue(tagConfigurationPage.getMessage().contains("Successful update."));
            logger.info("Pass: TC005.4: Verify that admin can update Issue Tag name - successfully executed");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 5, groups = {"Master", "Regression"}, dependsOnMethods = "updateIssueTagNameOnAdministration")
    public void checkUpdatedIssueTagOnIssueDetail() {
        IssueDetailPage issueDetailPage = new IssueDetailPage(driver);
        logger.info("TC005.5: Verify updated tag name is reflected on issue detail page.");
        try {
            logger.info("Step 1: Open Issue link on broser");
            driver.get(this.issueLink);
            Assert.assertTrue(issueDetailPage.getCreatedTags().contains("Updated Tag")
                    && !issueDetailPage.getCreatedTags().contains(issueTagArray1[0]));
            logger.info("Pass: TC005.5: Verify updated tag name is reflected on issue detail page.- successfully executed");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 6, groups = {"Master", "Regression"}, dependsOnMethods = "updateIssueTagNameOnAdministration")
    public void removeTagFromIssue() {
        IssueDetailPage issueDetailPage = new IssueDetailPage(driver);
        logger.info("TC005.6: Verify user can remove tag from issue page");
        try {
            logger.info("Step 1: Open Issue link on broser");
            driver.get(this.issueLink);
            logger.info("Step 2: Click on add tag btn");
            issueDetailPage.clickOnAddTagBtn();
            logger.info("Step 3: Click on cross icon to remove tags");
            issueDetailPage.removeTag("B Issue");
            issueDetailPage.removeTag("C Issue");
            issueDetailPage.removeTag("Updated Tag");
            issueDetailPage.clickOnTagSaveBtn();
            logger.info("Step 4: Click on save btn of tag");
            Thread.sleep(3000);
            Assert.assertTrue(!issueDetailPage.getCreatedTags().contains("B Issue")
                    && !issueDetailPage.getCreatedTags().contains("C Issue"));
            logger.info("Pass: TC005.6: Verify user can remove tag from issue page - successfully executed");
            this.updatedList = new ArrayList<>(issueDetailPage.getCreatedTags());
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }


    @Test(priority = 7, groups = {"Master", "Regression"}, dependsOnMethods = "removeTagFromIssue")
    public void deleteIssueTagFromTagConfiguration() {
        HeaderPage headerPage = new HeaderPage(driver);
        AdministrationPage administrationPage = new AdministrationPage(driver);
        PluginsPage pluginsPage = new PluginsPage(driver);
        TagConfigurationPage configurationPage = new TagConfigurationPage(driver);
        logger.info("TC005.7: Verify admin can delete tag from tag configuration");
        try {
            logger.info("Step 1: Click on Administrator in header");
            headerPage.clickOnAdministrator();
            logger.info("Step 2: Click on plugins");
            administrationPage.clickOnPlugins();
            logger.info("Step 3: Click on configure of tag plugin");
            pluginsPage.clickOnConfigureOfTagPlugin();
            logger.info("Step 4: Click on Issue tab");
            configurationPage.clickOnIssueTab();
            logger.info("Step 5: Click on Delete Btn of issue tag");
            configurationPage.clickOnDeleteBtnIssueTag("D Issue");
            logger.info("Step 6: Click on Confirm Btn of Delete Popup");
            configurationPage.clickOnConfirmDeleteBtn();
            Assert.assertTrue(configurationPage.getMessage().equalsIgnoreCase("Tag deleted successfully"));
            logger.info("Pass: TC005.7: Verify admin can delete tag from tag configuration - successfully executed");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 8, groups = {"Master", "Regression"}, dependsOnMethods = "deleteIssueTagFromTagConfiguration")
    public void deletedTagNotVisibleOnIssue() {
        IssueDetailPage issueDetailPage = new IssueDetailPage(driver);
        logger.info("TC005.8: Verify deleted tag not visible on issue pages");
        try {
            logger.info("Step 1: Open Issue link on broser");
            driver.get(this.issueLink);
            Assert.assertTrue(!issueDetailPage.getCreatedTags().contains("D Issue"));
            logger.info("Pass: TC005.8: Verify deleted tag not visible on issue pages - successfully executed");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }


    @Test(priority = 9, groups = {"Master", "Regression"}, dependsOnMethods = "deleteIssueTagFromTagConfiguration")
    public void deletedTagNotPresentInFilterTagDropdown() {
        HeaderPage headerPage = new HeaderPage(driver);
        IssuePage issueListPage = new IssuePage(driver);
        logger.info("TC005.9: Verify deleted tag not available on tag dropdown");
        try {
            logger.info("Step 1: Open Issues in header");
            headerPage.clickOnIssues();
            logger.info("Step 2: Add Tag Filter");
            issueListPage.selectFilter("Tags");
            Assert.assertTrue(!issueListPage.getIssueTagOptions().contains("D Issue"));
            logger.info("Pass: TC005.9: Verify deleted tag not available on tag dropdwon - successfully executed");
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
