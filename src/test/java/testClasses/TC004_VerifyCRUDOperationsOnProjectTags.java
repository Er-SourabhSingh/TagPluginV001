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

public class TC004_VerifyCRUDOperationsOnProjectTags extends BaseClass {

    String testProject = "Test Project For Creating Tag";
    String[] projectTagArray = new String[]{"A Project Tag", "B Project Tag", "C Project Tag", "D Project Tag"};

    List<String> updatedTagArray;

    @BeforeClass
    public void loginAsAdmin() {
        LoginPage loginPage = new LoginPage(driver);
        logger.info("Pre Condition: Login as admin");
        try {
            logger.info("Pre 1: Enter as admin user");
            loginPage.setTxtUserName(properties.getProperty("adminUser"));
            logger.info("Pre 2: Enter user password");
            loginPage.setTxtUserPassword(properties.getProperty("adminPassword"));
            logger.info("Pre 3: Click on Login btn");
            loginPage.clickBtnLogin();
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 1, groups = {"Sanity", "Master", "Regression"})
    public void createTagsWhileCreatingProject() {
        HeaderPage headerPage = new HeaderPage(driver);
        ProjectsPage projectsPage = new ProjectsPage(driver);
        ProjectFormPage projectFormPage = new ProjectFormPage(driver);
        logger.info("TC004.1: Verify that create from project from");
        try {
            logger.info("Step 1: Click on projects in header");
            headerPage.clickOnProjects();
            logger.info("Step 2: Check project is exist or not");
            if (!projectsPage.getProjectsName().contains(this.testProject) || projectsPage.getProjectsName().isEmpty()) {
                logger.info("Step 3: Click on add new project btn");
                projectsPage.clickOnAddProjectBtn();
                logger.info("Step 4: Enter project name");
                projectFormPage.setTxtProjectName(this.testProject);
                logger.info("Step 5: Click on projects in header");
                for (String tags : this.projectTagArray) {
                    projectFormPage.setTxtTagsName(tags);
                    projectFormPage.clickOnEnter();
                }
                logger.info("Step 6: Click on create btn");
                projectFormPage.clickOnCreate();
            }

            List<String> actual = projectFormPage.getCreatedTags();
            List<String> expected = Arrays.asList(this.projectTagArray);
            Assert.assertEquals(new ArrayList<>(actual), new ArrayList<>(expected));
            logger.info("Pass: TC004.1: Verify that create from project from - successfully excuted");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }

    }


    @Test(priority = 2, groups = {"Master", "Regression"}, dependsOnMethods = "createTagsWhileCreatingProject")
    public void readCreatedTagInProjectTabOfTagConfiguration() {
        HeaderPage headerPage = new HeaderPage(driver);
        AdministrationPage administrationPage = new AdministrationPage(driver);
        PluginsPage pluginsPage = new PluginsPage(driver);
        TagConfigurationPage tagConfigurationPage = new TagConfigurationPage(driver);

        logger.info("TC004.2: Verify that created tag in project form avilable inside project tab of tag configuration");
        try {
            logger.info("Step 1: Click on Administrator in header");
            headerPage.clickOnAdministrator();
            logger.info("Step 2: Click on Plugins");
            administrationPage.clickOnPlugins();
            logger.info("Step 3: Click on configure of tag plugin");
            pluginsPage.clickOnConfigureOfTagPlugin();
            logger.info("Step 4: Click on project tab");
            tagConfigurationPage.clickOnProjectTab();
            List<String> expected = Arrays.asList(this.projectTagArray);
            Assert.assertTrue(tagConfigurationPage.getTagsListOfProjectTab().containsAll(expected));
            logger.info("Pass: TC004.2: Verify that created tag in project form avilable inside project tab of tag configuration - Successfully excuted");
            tagConfigurationPage.clickOnPageNumber("1");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }

    }

    @Test(priority = 3, groups = {"Master", "Regression"}, dependsOnMethods = "readCreatedTagInProjectTabOfTagConfiguration")
    public void updateProjectTagNameOnAdministration() {
        TagConfigurationPage tagConfigurationPage = new TagConfigurationPage(driver);
        TagEditFormPage tagEditFormPage = new TagEditFormPage(driver);
        logger.info("TC004.3: Verify that admin can update project tag name");
        try {
            logger.info("Step 1: Click on project tab");
            tagConfigurationPage.clickOnProjectTab();
            logger.info("Step 2: Click on page number 1 if not on first page");
            tagConfigurationPage.clickOnPageNumber("1");
            logger.info("Step 3: Click on Edit icon of A Project Tag");
            tagConfigurationPage.clickOnEditIconOfProjectTag("A Project Tag");
            logger.info("Step 4: Clear and Enter Updated Tag");
            tagEditFormPage.setTxtEditTag("Updated Tag");
            logger.info("Step 5: Click on Save Btn");
            tagEditFormPage.clickOnSave();
            Assert.assertTrue(tagConfigurationPage.getMessage().contains("Successful update."));
            logger.info("Pass: TC004.3: Verify that admin can update project tag name - Successfully Executed");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 4, groups = {"Master", "Regression"}, dependsOnMethods = "updateProjectTagNameOnAdministration")
    public void checkUpdatedProjectTagInsideProjectForm() {
        HeaderPage headerPage = new HeaderPage(driver);
        ProjectsPage projectsPage = new ProjectsPage(driver);
        ProjectFormPage projectFormPage = new ProjectFormPage(driver);
        logger.info("TC004.4: Verify updated tag visible inside project's setting");
        try {
            logger.info("Step 1: Click on projects in header");
            headerPage.clickOnProjects();
            logger.info("Step 2: Click on project name");
            projectsPage.clickOnProjectName(this.testProject);
            logger.info("Step 3: Click on Project' Setting in submenu");
            headerPage.clickOnProjectSetting();
            Assert.assertTrue(projectFormPage.getCreatedTags().contains("Updated Tag")
                    && !projectFormPage.getCreatedTags().contains(projectTagArray[0]));
            logger.info("Pass: TC004.4: Verify updated tag visible inside project's setting - su");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 5, groups = {"Master", "Regression"}, dependsOnMethods = "checkUpdatedProjectTagInsideProjectForm")
    public void removeTagFromProjectFrom() {
        ProjectFormPage projectFormPage = new ProjectFormPage(driver);
        logger.info("TC004.5: Verify user can remove tag from project");
        try {
            logger.info("Step 1: Click on Cross icon of tags to remove tag");
            projectFormPage.removeTag("B Project Tag");
            projectFormPage.removeTag("C Project Tag");
            projectFormPage.removeTag("Updated Tag");
            logger.info("Step 2: Click on save btn");
            projectFormPage.clickOnProjectSaveBtn();
            Assert.assertTrue(!projectFormPage.getCreatedTags().contains("B Project Tag")
                    && !projectFormPage.getCreatedTags().contains("C Project Tag"));
            logger.info("Pass: TC004.5: Verify user can remove tag from project - Successfully executed");
            this.updatedTagArray = new ArrayList<>(projectFormPage.getCreatedTags());
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 6, groups = {"Master", "Regression"}, dependsOnMethods = "removeTagFromProjectFrom")
    public void deleteProjectTagFromTagConfiguration() {
        HeaderPage headerPage = new HeaderPage(driver);
        AdministrationPage administrationPage = new AdministrationPage(driver);
        PluginsPage pluginsPage = new PluginsPage(driver);
        TagConfigurationPage configurationPage = new TagConfigurationPage(driver);
        logger.info("TC004.6: Verify admin user can delete project tag from tag configuration");
        try {
            logger.info("Step 1: Click on Administrator");
            headerPage.clickOnAdministrator();
            logger.info("Step 2: Click on Plugins");
            administrationPage.clickOnPlugins();
            logger.info("Step 3: Click on tag plugin's configure lnk");
            pluginsPage.clickOnConfigureOfTagPlugin();
            logger.info("Step 4: Click on Project tab");
            configurationPage.clickOnProjectTab();
            logger.info("Step 5: Click on Delete btn of project tag");
            configurationPage.clickOnDeleteBtnProjectTag("D Project Tag");
            logger.info("Step 6: Click on Confirm btn of delete confirmation popup");
            configurationPage.clickOnConfirmDeleteBtn();
            Assert.assertTrue(configurationPage.getMessage().equalsIgnoreCase("Tag deleted successfully"));
            logger.info("Pass: TC004.6: Verify admin user can delete project tag from tag configuration - Successfully Executed");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 7, groups = {"Master", "Regression"}, dependsOnMethods = "deleteProjectTagFromTagConfiguration")
    public void deletedTagNotVisibleInProjectSetting() {
        HeaderPage headerPage = new HeaderPage(driver);
        ProjectsPage projectsPage = new ProjectsPage(driver);
        ProjectFormPage projectFormPage = new ProjectFormPage(driver);
        logger.info("TC004.7: Verify Delete tag not visible inside project setting");
        try {
            logger.info("Step 1: Click on projects in header");
            headerPage.clickOnProjects();
            logger.info("Step 2: Click on project name");
            projectsPage.clickOnProjectName(this.testProject);
            logger.info("Step 3: Click on Project' Setting in submenu");
            headerPage.clickOnProjectSetting();
            Assert.assertTrue(!projectFormPage.getCreatedTags().contains("D Project Tag"));
            logger.info("Pass: TC004.7: Verify Delete tag not visible inside project setting - Successfully Executed");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 8, groups = {"Master", "Regression"}, dependsOnMethods = "deleteProjectTagFromTagConfiguration")
    public void deletedTagNotVisibleInProjectTagColumnInListView() {
        HeaderPage headerPage = new HeaderPage(driver);
        ProjectsPage projectsPage = new ProjectsPage(driver);
        logger.info("TC004.8: Verify Delete tag not visible in tag column");
        try {
            logger.info("Step 1: Click on Projects in header");
            headerPage.clickOnProjects();
            logger.info("Step 2: Click on expand button in filter");
            projectsPage.clickOnExpandColpasedOption();
            logger.info("Step 3: Click on radio button of list");
            projectsPage.clickOnListRadioBtn();
            logger.info("Step 4: Select tag column from available dropdown");
            projectsPage.selectTagsColumn();
            logger.info("Step 5: Click on add column '->' btn");
            projectsPage.clickOnAddColoumBtn();
            logger.info("Step 6: Click on Apply btn");
            projectsPage.clickOnApplyBtn();
            Assert.assertTrue(!projectsPage.getProjectTags(this.testProject).contains("D Project Tag"));
            logger.info("Pass: TC004.8: Verify Delete tag not visible inside project setting - Successfully executed");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 9, groups = {"Master", "Regression"}, dependsOnMethods = "deleteProjectTagFromTagConfiguration")
    public void deletedTagNotPresentInFilterTagDropdown() {
        HeaderPage headerPage = new HeaderPage(driver);
        ProjectsPage projectsPage = new ProjectsPage(driver);
        logger.info("TC004.9: Verify deleted tag not visible inside the tag dropdown");
        try {
            logger.info("Step 1: Click on Projects in header");
            headerPage.clickOnProjects();
            logger.info("Step 2: Select Tag filter from add fiter dropdown");
            projectsPage.selectFilter("Tags");
            Assert.assertTrue(!projectsPage.getProjectTagOptions().contains("D Project Tag"));
            logger.info("Pass: TC004.9: Verify deleted tag not visible inside the tag dropdown - Successfully Executed");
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
