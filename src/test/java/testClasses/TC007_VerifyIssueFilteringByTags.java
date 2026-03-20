package testClasses;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pageObjects.*;
import testBase.BaseClass;
import utilities.DataProviders;
import utilities.ExcelUtility;

import java.util.List;

public class TC007_VerifyIssueFilteringByTags extends BaseClass {
    String testProject = "Test Project For Issue Filtering Test";
    int i = 1;

    @BeforeClass
    public void loginAsAdminAndCreateDummyProject() {
        LoginPage loginPage = new LoginPage(driver);
        HeaderPage headerPage = new HeaderPage(driver);
        ProjectsPage projectsPage = new ProjectsPage(driver);
        ProjectFormPage projectFormPage = new ProjectFormPage(driver);
        logger.info("Starting: login as Admin And Create Dummy Project and create issue with tags");
        try {
            loginPage.setTxtUserName(properties.getProperty("adminUser"));
            loginPage.setTxtUserPassword(properties.getProperty("adminPassword"));
            loginPage.clickBtnLogin();

            headerPage.clickOnProjects();
            if (!projectsPage.getProjectsName().contains(this.testProject)) {
                projectsPage.clickOnAddProjectBtn();
                projectFormPage.setTxtProjectName(this.testProject);
                projectFormPage.checkCheckBoxIssueTracking();//issue tracking must be enabled
                projectFormPage.clickOnCreate();
                createIssueWithTags();
            }
        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }


    public void createIssueWithTags() {
        HeaderPage headerPage = new HeaderPage(driver);
        IssuePage issuePage = new IssuePage(driver);
        IssueFormPage issueFromPage = new IssueFormPage(driver);
        IssueDetailPage issueDetailPage = new IssueDetailPage(driver);

        try {
            headerPage.clickOnIssues();
            String path = ".\\testData\\Issue_Tables.xlsx";
            ExcelUtility excelUtility = new ExcelUtility(path);
            int totalRows = excelUtility.getRowCount("Issues with Tags");

            for (int i = 1; i <= totalRows; i++) {
                String subject = excelUtility.getCellData("Issues with Tags", i, 0);
                String tags = excelUtility.getCellData("Issues with Tags", i, 1);// single tag
                if (!issuePage.getSubjectList().contains(subject) || issuePage.getSubjectList().isEmpty()) {
                    issuePage.clickNewIssueBtn();
                    issueFromPage.setTxtSubject(subject);
                    issueFromPage.setTxtTag(tags);
                    issueFromPage.clickOnEnter();
                    issueFromPage.clickOnCreateBtn();
                    Assert.assertTrue(issueDetailPage.getSuccessMessage().matches("Issue #[0-9]+ created."));
                    headerPage.clickOnIssues();
                }
            }

        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }

    @Test(priority = 1, groups = {"Regression", "Master", "Data Driven"}, dataProvider = "issues's tags", dataProviderClass = DataProviders.class)
    public void filterIssueOnTheBasisOfTag(String tag, String subject) {
        DataProviders dataProviders = new DataProviders();
        IssuePage issuePage = new IssuePage(driver);
        logger.info("TC007: Verify issue filteration on the basis of tag");
        try {
            logger.info("Step 1: Select Tags filter");
            issuePage.selectFilter("Tags");
            logger.info("Step 2: Select tag from tags dropdown");
            issuePage.selectTags(new String[]{tag});
            logger.info("Step 3: Click on Apply btn");
            issuePage.clickApply();
            List<String> actual = issuePage.getSubjectList();
            logger.info("Step 4: set actutal output");
            dataProviders.setActualOutputAndResultForIssueFilter(actual, i++);
            issuePage.clickClear();
            logger.info("Pass: TC007: Verify issue filteration on the basis of tag - successfully executed");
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
