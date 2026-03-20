package testClasses;

import org.apache.logging.log4j.LogManager;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageObjects.*;
import testBase.BaseClass;
import utilities.DataProviders;
import utilities.ExcelUtility;

import java.util.*;

public class TC002_VerifyProjectTagsUsingDataDrivenTesting extends BaseClass {

    int i = 0;
    int j = 1;

    @BeforeClass
    public void loginAsAdminGoToProjectsPage() {
        logger = LogManager.getLogger(this.getClass());
        LoginPage loginPage = new LoginPage(driver);
        HeaderPage headerPage = new HeaderPage(driver);
        try {
            logger.info("Precondition: login as admin go to Projects page");
            loginPage.setTxtUserName(properties.getProperty("adminUser"));
            loginPage.setTxtUserPassword(properties.getProperty("adminPassword"));
            loginPage.clickBtnLogin();
            headerPage.clickOnProjects();
        } catch (Exception e) {
           logger.error(e);
           Assert.fail();
        }
    }

    @Test(priority = 1, groups = {"Master", "Regression"})
    public void createProjectsWithTags() {
        ProjectsPage projectsPage = new ProjectsPage(driver);
        ProjectFormPage projectFormPage = new ProjectFormPage(driver);
        HeaderPage headerPage = new HeaderPage(driver);
        logger.info("TC002.1: Check that tags created and added in tags field as list on project.");
        try {

            String path = ".\\testData\\Project_Tags.xlsx";

            ExcelUtility excelUtility = new ExcelUtility(path);
            int totalRowCount = excelUtility.getRowCount("Projects");
            for (int i = 1; i <= totalRowCount; i++) {
                String projectName = excelUtility.getCellData("Projects", i, 0);
                String tagsString = excelUtility.getCellData("Projects", i, 1);

                tagsString = tagsString.replaceAll("\\s*,\\s*", ","); // Remove spaces around commas
                String[] tagsArray = tagsString.split(",");
                if (!projectsPage.getProjectsName().contains(projectName)) {
                    logger.info("Step "+i+".1: Click On add project btn");
                    projectsPage.clickOnAddProjectBtn();
                    logger.info("Step "+i+".2: Enter project Name");
                    projectFormPage.setTxtProjectName(projectName);
                    logger.info("Step "+i+".3: Enter Tags in tag filed on project form");
                    for (String tag : tagsArray) {
                        projectFormPage.setTxtTagsName(tag);
                        projectFormPage.clickOnEnter();
                    }
                    Assert.assertEquals(new ArrayList<>(projectFormPage.getCreatedTags()), new ArrayList<>(Arrays.asList(tagsArray)), "Tags do not match the expected list!");
                    logger.info("Pass: Tag Creation on Creating project");
                    projectFormPage.clickOnCreate();
                    headerPage.clickOnProjects();
                }
            }

        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 2, groups = {"Data Driven"}, dataProvider = "Projects And Tags Data", dataProviderClass = DataProviders.class, dependsOnMethods = "createProjectsWithTags")
    public void verifyThatCreatedTagDisplayOnProjectListPage(String projectName, String[] tags) {
        HeaderPage headerPage = new HeaderPage(driver);
        ProjectsPage projectsPage = new ProjectsPage(driver);
        logger.info("TC002.2: Verify that Created tag available in tags column");
        try {

            if (i == 0) {
                logger.info("Step 1: Click on Projects");
                headerPage.clickOnProjects();
                logger.info("Step 1: Click on Expand btn in filter section");
                projectsPage.clickOnExpandColpasedOption();
                logger.info("Step 2: Select list Radio Btn");
                projectsPage.clickOnListRadioBtn();
                logger.info("Step 3: Select Tag Option From Available Option");
                projectsPage.selectTagsColumn();
                logger.info("Step 4: Click On Add Column Btn to Move tag from available to slected Column");
                projectsPage.clickOnAddColoumBtn();
                logger.info("Step 5: Click on Apply");
                projectsPage.clickOnApplyBtn();
                i++;
            }

            List<String> actualTags = projectsPage.getProjectTags(projectName);
            List<String> expectedTags = Arrays.asList(tags);

            Assert.assertEquals(new HashSet<>(actualTags), new HashSet<>(expectedTags), "Tags do not match the expected list!");
            logger.info("Pass TC002.2 : Tags column available and created tags for the project also available in tags column");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 3, groups = {"Data Driven"}, dataProvider = "Tag Data for Filtering Projects", dataProviderClass = DataProviders.class, dependsOnMethods = "createProjectsWithTags")
    public void verifyProjectsFilterOnTheBasisOfTags(String tags[], String[] projectName) {
        ProjectsPage projectsPage = new ProjectsPage(driver);
        DataProviders dataProviders = new DataProviders();
        logger.info("TC002.3: Verify that project filter on the baisis of Selected tags");
        try {
            if (j == 1) {
                projectsPage.clickOnClear();
            }
            logger.info("Step 1: Select Tag Fiter From Add Filter Dropdown");
            projectsPage.selectFilter("Tags");
            logger.info("Step 2: Select "+ tags);
            projectsPage.selectTags(tags);
            logger.info("Step 3: Click on Apply btn");
            projectsPage.clickOnApplyBtn();
            List<String> expected = Arrays.asList(projectName);
            List<String> actual = projectsPage.getProjectsName();
            logger.info("Step 4: Set Actual Resul in Excel File");
            dataProviders.setActualResultForFilterProject(actual, j++);
            logger.info("Step 5: Click on Clear btn");
            projectsPage.clickOnClear();
            Assert.assertEquals(new HashSet<>(actual), new HashSet<>(expected));
            logger.info("Pass: TC002.3 : Verify that project filter on the baisis of Selected tags");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 4, groups = {"Master", "Regression"})
    public void testCreatedTagsVisibilityInPluginConfiguration() {
        logger.info("TC002.4: Verify that the created tags for a project are visible under the Tags Plugin Configuration's Project tab");
        HeaderPage headerPage = new HeaderPage(driver);
        AdministrationPage administrationPage = new AdministrationPage(driver);
        PluginsPage pluginsPage = new PluginsPage(driver);
        TagConfigurationPage tagConfigurationPage = new TagConfigurationPage(driver);

        try {
            logger.info("Step 1: Click on administrator");
            headerPage.clickOnAdministrator();
            logger.info("Step 2: Click on Plugin");
            administrationPage.clickOnPlugins();
            logger.info("Step 3: Click on Tag Plugin's Configure");
            pluginsPage.clickOnConfigureOfTagPlugin();
            logger.info("Step 4: click on Project Tab");
            tagConfigurationPage.clickOnProjectTab();
            List<String> listOfProjectTags = new ArrayList<>(tagConfigurationPage.getTagsListOfProjectTab());
            Set<String> uniqueTag = new HashSet<>(listOfProjectTags);
            Assert.assertEquals(listOfProjectTags.size(), uniqueTag.size());
            logger.info("Pass: TC002.4: Verify that the created tags for a project are visible under the Tags Plugin Configuration's Project tab");
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }

    }

    @AfterClass
    public void logOutAsAdmin() {
        HeaderPage headerPage = new HeaderPage(driver);
        AdministrationPage administrationPage = new AdministrationPage(driver);
        AdminProjectsPage adminProjectsPage = new AdminProjectsPage(driver);
        try {
            headerPage.clickOnAdministrator();
            administrationPage.clickOnProjects();
            String path = ".\\testData\\Project_Tags.xlsx";
            ExcelUtility excelUtility = new ExcelUtility(path);
            int totalRowCount = excelUtility.getRowCount("Projects");
            for (int i = 1; i <= totalRowCount; i++) {
                String projectName = excelUtility.getCellData("Projects", i, 0);
                Thread.sleep(2000);
                adminProjectsPage.clickOnDeleteIconOnProjectList(projectName);
                adminProjectsPage.clickOnConfirmDeleteBTn();
            }

            headerPage.clickOnLogout();
        } catch (Exception e) {
            logger.error(e);
        }
    }


}
