package testClasses;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageObjects.*;
import testBase.BaseClass;
import utilities.DataProviders;
import utilities.ExcelUtility;

public class TC003_VerifyTagPermissionsUsingDataDrivenTesting extends BaseClass {

    int i = 1;
    int j = 1;
    int k = 1;
    String projectName = "ProjectTags";

    @BeforeClass
    public void loginAsAdminCreateProjectAndMemberInProjectsWithRoles() {
        LoginPage loginPage = new LoginPage(driver);
        HeaderPage headerPage = new HeaderPage(driver);
        ProjectsPage projectsPage = new ProjectsPage(driver);
        ProjectFormPage projectFormPage = new ProjectFormPage(driver);
        logger.info("Preconditions: If Project Not Created then Create Project Name with TestTags and add user with roles and if not created simply open the project");
        try {
            logger.info("Pre 1: Login As admin");

            loginPage.setTxtUserName(properties.getProperty("adminUser"));
            loginPage.setTxtUserPassword(properties.getProperty("adminPassword"));
            loginPage.clickBtnLogin();

            try {
                headerPage.clickOnProjects();
                projectsPage.selectFilter("Project");
                logger.info("Pre 2: Check that project "+projectName+" is already exist or not");
                if (!projectsPage.getProjectsName().contains(projectName) || projectsPage.getProjectsName().isEmpty()) {
                    logger.info("Pre 3: Click on add project btn");
                    projectsPage.clickOnAddProjectBtn();
                    logger.info("Pre 4: Enter Project Name");
                    projectFormPage.setTxtProjectName(projectName);
                    logger.info("Pre 5: Enter Tag");
                    projectFormPage.setTxtTagsName("Project Tag 1");
                    logger.info("Pre 6: Click on enter");
                    projectFormPage.clickOnEnter();
                    logger.info("Pre 7: Click on create btn");
                    projectFormPage.clickOnCreate();
                    logger.info("Pre 8: Click on Memeber Tab");
                    projectFormPage.clickOnMemberTab();

                    String path = ".\\testData\\TagData.xlsx";
                    ExcelUtility excelUtility = new ExcelUtility(path);
                    int rowCount = excelUtility.getRowCount("AssignRoles");

                    for (int i = 1; i <= rowCount; i++) {
                        String userName = excelUtility.getCellData("AssignRoles", i, 1);
                        String userRole = excelUtility.getCellData("AssignRoles", i, 2);
                        if (projectFormPage.getMembersList().size() >= rowCount) {
                            break;
                        }
                        logger.info("Pre 9."+i+": Check that memebrs is added or not");
                        if (!projectFormPage.getMembersList().contains(userName) || projectFormPage.getMembersList().isEmpty()) {
                            logger.info("Pre 10."+i+": Click on add new memeber btn");
                            projectFormPage.clickOnNewMemberBtn();
                            logger.info("Pre 11."+i+": Select memeber");
                            projectFormPage.selectMemeber(userName);
                            logger.info("Pre 12."+i+": Select Role");
                            projectFormPage.selectRole(userRole);
                            logger.info("Pre 13."+i+": Click on add btn of member");
                            projectFormPage.clickOnAddBtnOfMemeber();
                        }
                    }
                }

                logger.info("Pre 14: Click on logout");
                headerPage.clickOnLogout();

            } catch (Exception e) {
                logger.error(e);
            }
        } catch (Exception e) {
            logger.error(e);
        }
    }


    @Test(priority = 1, groups = {"Data Driven", "Regression"}, dataProvider = "Login Data", dataProviderClass = DataProviders.class)
    public void validateManageIssueTagPermissionForIssueCreationFormDDT(String userName, String password) {

        HeaderPage headerPage = new HeaderPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        ProjectsPage projectsPage = new ProjectsPage(driver);
        IssuePage issueListPage = new IssuePage(driver);
        IssueFormPage issueFromPage = new IssueFormPage(driver);

        logger.info("TC003.1: Validate Manage Issue Tag Permission on issue creation form");

        try {
            logger.info("Step 1: Enter user name "+ userName);
            loginPage.setTxtUserName(userName);
            logger.info("Step 2: Enter password");
            loginPage.setTxtUserPassword(password);
            logger.info("Step 3: Click on login btn");
            loginPage.clickBtnLogin();
            logger.info("Step 4: Click on projects in header");
            headerPage.clickOnProjects();
            logger.info("Step 5: Enter user name "+ userName);
            logger.info("Step 6: Click Project Tags to open");
            projectsPage.clickOnProjectName(this.projectName);
            logger.info("Step 7: Click on Issue in header");
            headerPage.clickOnIssues();
            logger.info("Step 8: Click Add New Issue Btn");
            issueListPage.clickNewIssueBtn();
            DataProviders dataProvider = new DataProviders();
            logger.info("Step 9: Set Reult in Excel file");
            dataProvider.setResultForIssueTagPermission(issueFromPage.isTagFieldDisplayed(), i++);
            headerPage.clickOnLogout();
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 2, groups = {"Regression"}, dependsOnMethods = "validateManageIssueTagPermissionForIssueCreationFormDDT")
    public void validateManageIssueTagPermissionForIssueDetail() {
        HeaderPage headerPage = new HeaderPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        ProjectsPage projectsPage = new ProjectsPage(driver);
        IssuePage issueListPage = new IssuePage(driver);
        IssueFormPage issueFromPage = new IssueFormPage(driver);
        IssueDetailPage issueDetailPage = new IssueDetailPage(driver);
        logger.info("TC003.2: Validate Manage Issue Tag Permission on issue Detail Page");
        try {
            logger.info("Pre-Condition: Create issue inside a project and get url of created issue");
            logger.info("Pre 1: Enter admin user name");
            loginPage.setTxtUserName(properties.getProperty("adminUser"));
            logger.info("Pre 2: Enter password");
            loginPage.setTxtUserPassword(properties.getProperty("adminPassword"));
            logger.info("Pre 3: Click on login btn");
            loginPage.clickBtnLogin();
            logger.info("Pre 4: Click on projects in header");
            headerPage.clickOnProjects();
            logger.info("Pre 5: Click on prject name");
            projectsPage.clickOnProjectName(this.projectName);
            logger.info("Pre 6: Click on issues in header");
            headerPage.clickOnIssues();
            logger.info("Pre 7: Click on add new issue btn");
            issueListPage.clickNewIssueBtn();
            logger.info("Pre 8: Enter subject name");
            issueFromPage.setTxtSubject("Issue Tag permission Check");
            logger.info("Pre 9: Click on create btn");
            issueFromPage.clickOnCreateBtn();
            logger.info("Pre 10: get url of issue after creating");
            String issueUrl = driver.getCurrentUrl();
            logger.info("Pre 10: Click on logout");
            headerPage.clickOnLogout();
            String path = ".\\testData\\TagData.xlsx";
            ExcelUtility excelUtility = new ExcelUtility(path);
            int totalRows = excelUtility.getRowCount("Credentials");

            logger.info("Steps:");
            for (int i = 1; i <= totalRows; i++) {
                String userName = excelUtility.getCellData("Credentials", i, 0);
                String userPassword = excelUtility.getCellData("Credentials", i, 4);
                logger.info("Step 1."+i+": Enter user name");
                loginPage.setTxtUserName(userName);
                logger.info("Step 2."+i+": Enter password");
                loginPage.setTxtUserPassword(userPassword);
                logger.info("Step 3."+i+": Click on login btn");
                loginPage.clickBtnLogin();
                logger.info("Step 4."+i+": Open Issue detail page url");
                driver.get(issueUrl);
                boolean addTagFlag = issueDetailPage.isAddTagBtnDisplayed();

                logger.info("Step 5."+i+": Set Result in Excel file");
                if (addTagFlag) {
                    if (excelUtility.getCellData("AssignRoles", i, 5).equalsIgnoreCase("Yes")) {
                        Assert.assertTrue(true);
                    } else {
                        Assert.assertTrue(false);
                    }

                } else {
                    if (excelUtility.getCellData("AssignRoles", i, 5).equalsIgnoreCase("No")) {
                        Assert.assertTrue(true);
                    } else {
                        Assert.assertTrue(false);
                    }
                }

                headerPage.clickOnLogout();
            }
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 3, groups = {"Data Driven", "Regression"}, dataProvider = "Login Data", dataProviderClass = DataProviders.class)
    public void validateManageProjectTagPermissionForProjectCreationFormDDT(String userName, String userPassword) {
        HeaderPage headerPage = new HeaderPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        ProjectsPage projectsPage = new ProjectsPage(driver);
        ProjectFormPage projectFormPage = new ProjectFormPage(driver);
        logger.info("TC003.3: Validate Manage Project Tag Permission on Project Form Page");
        try {
            logger.info("Step 1: Enter user name");
            loginPage.setTxtUserName(userName);
            logger.info("Step 2: Enter password");
            loginPage.setTxtUserPassword(userPassword);
            logger.info("Step 3: Click on login btn");
            loginPage.clickBtnLogin();
            logger.info("Step 4: Click on projects in header");
            headerPage.clickOnProjects();
            logger.info("Step 5: Click on add new project btn");
            projectsPage.clickOnAddProjectBtn();
            DataProviders dataProvider = new DataProviders();
            logger.info("Step 6: Set Result in excel file");
            dataProvider.setResultForProjectTagPermission(projectFormPage.isTagsInputFieldDisplayed(), j++);
            logger.info("Step 7: Click on logout");
            headerPage.clickOnLogout();
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 3, groups = {"Data Driven", "Regression"}, dataProvider = "Login Data", dataProviderClass = DataProviders.class)
    public void validateManageTimeTagPermissionForLogTimeFormDDT(String userName, String userPassword) {
        HeaderPage headerPage = new HeaderPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        ProjectsPage projectsPage = new ProjectsPage(driver);
        SpentTimePage spentTimePage = new SpentTimePage(driver);
        SpentTimeFormPage logTimeFormPage = new SpentTimeFormPage(driver);
        logger.info("TC003.4: Validate Manage Time Tag Permission on Spent Time Form");
        try {
            logger.info("Step 1: Enter user name");
            loginPage.setTxtUserName(userName);
            logger.info("Step 2: Enter password");
            loginPage.setTxtUserPassword(userPassword);
            logger.info("Step 3: Click on login btn");
            loginPage.clickBtnLogin();
            logger.info("Step 4: Click on project in header");
            headerPage.clickOnProjects();
            logger.info("Step 5: Click on project name to open project");
            projectsPage.clickOnProjectName(this.projectName);
            headerPage.clickOnSpentTime();
            logger.info("Step 6: Click on add log btn");
            spentTimePage.clickOnAddLogTimeBtn();
            DataProviders dataProvider = new DataProviders();
            logger.info("Step 7: Set Result in excel file");
            dataProvider.setResultForTimeTagPermission(logTimeFormPage.isTagFieldDisplayed(), k++);
            logger.info("Step 8: Click on logout");
            headerPage.clickOnLogout();

        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }


}
