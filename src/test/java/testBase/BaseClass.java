package testBase;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.Assert;
import org.testng.annotations.*;
import pageObjects.*;
import utilities.ExcelUtility;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

public class BaseClass {

    public static WebDriver driver;
    public static Logger logger;
    public static Properties properties;

    @BeforeSuite(groups = {"Sanity", "Regression", "Master", "Data Driven"})
    @Parameters({"os", "browser"})
    public void setup(String os, String br) throws IOException {
        logger = LogManager.getLogger(this.getClass());

        FileReader fileReader = new FileReader("./src//test//resources//config.properties");
        properties = new Properties();
        properties.load(fileReader);

        if (properties.getProperty("execution_env").equalsIgnoreCase("remote")) {
            DesiredCapabilities capabilities = new DesiredCapabilities();

            if (os.equalsIgnoreCase("window")) {
                capabilities.setPlatform(Platform.WIN11);
            } else if (os.equalsIgnoreCase("mac")) {
                capabilities.setPlatform(Platform.MAC);
            } else {
                System.out.println("os is invalid");
                return;
            }

            switch (br.toLowerCase()) {
                case "chrome":
                    capabilities.setBrowserName("chrome");
                    break;
                case "edge":
                    capabilities.setBrowserName("edge");
                    break;
                case "firefox":
                    capabilities.setBrowserName("firefox");
                    break;
                default:
                    System.out.println("invalid browser");
                    return;
            }
            driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), capabilities);
        } else if (properties.getProperty("execution_env").equalsIgnoreCase("local")) {
            switch (br.toLowerCase()) {
                case "chrome":
                    ChromeOptions chromeOptions = new ChromeOptions();
                    //chromeOptions.addArguments("--headless");//Enable headless mode
                    //chromeOptions.addArguments("--window-size=1980,1080");//Set Screen Size
                    //chromeOptions.addArguments("--disable-gpu");//Disable GPU acceleration (some time needed for headless)
                    chromeOptions.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
                    chromeOptions.setExperimentalOption("useAutomationExtension", false);
                    driver = new ChromeDriver(chromeOptions);
                    break;
                case "edge":
                    EdgeOptions edgeOptions = new EdgeOptions();
                    //edgeOptions.addArguments("--headless"); // Run in headless mode
                    //edgeOptions.addArguments("--disable-gpu"); // Disable GPU for better performance*//*
                    edgeOptions.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
                    edgeOptions.setExperimentalOption("useAutomationExtension", false);
                    WebDriver driver = new EdgeDriver(edgeOptions);
                    break;
                case "firefox":
                    FirefoxOptions firefoxOptions = new FirefoxOptions();
                    //firefoxOptions.addArguments("--headless");// Run in headless mode
                    //firefoxOptions.addArguments("--disable-gpu"); // Disable GPU for better performance
                    firefoxOptions.addPreference("dom.webdriver.enabled", false);
                    firefoxOptions.addPreference("useAutomationExtension", false);
                    driver = new FirefoxDriver(firefoxOptions);
                    break;
                default:
                    System.out.println("invalid browser");
                    return;
            }
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(properties.getProperty("url1"));
        driver.manage().window().maximize();
    }

    @AfterSuite(groups = {"Sanity", "Master", "Regression", "Data Driven"})
    public void tearDown() {
        driver.quit();
    }


    public String captureScreen(String tName) throws IOException {
        String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());

        TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
        File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);

        String targetFilePath = System.getProperty("user.dir") + "\\screenshots\\" + tName + "_" + timeStamp + ".png";
        File targetFile = new File(targetFilePath);

        sourceFile.renameTo(targetFile);

        return targetFilePath;
    }

   /* @BeforeTest
    public void preConditionsCreateCredentialsAndRole(){
        LoginPage loginPage = new LoginPage(driver);
        HeaderPage headerPage = new HeaderPage(driver);
        AdministrationPage administrationPage = new AdministrationPage(driver);
        UsersPage usersPage = new UsersPage(driver);
        UserFormPage userFormPage = new UserFormPage(driver);
        RolesAndPermissionsPage rolesAndPermissionsPage = new RolesAndPermissionsPage(driver);
        RoleFormPage roleFormPage = new RoleFormPage(driver);
        try {

            loginPage.setTxtUserName(properties.getProperty("adminUser"));
            loginPage.setTxtUserPassword(properties.getProperty("adminPassword"));
            loginPage.clickBtnLogin();

            headerPage.clickOnAdministrator();
            administrationPage.clickOnUsers();

            String path = ".\\testData\\TagData.xlsx"; //Taking xl file from testData

            ExcelUtility excelUtility = new ExcelUtility(path); //Creating xlUtility object
            int totalRowCount = excelUtility.getRowCount("Credentials");
            int totalColCount = excelUtility.getCellCount("Credentials",1);

            String credentials[][] = new String[totalRowCount][totalColCount];
            for(int i = 1; i <= totalRowCount; i++){
                if(!usersPage.getUserList().contains(excelUtility.getCellData("Credentials",i,0))) {

                    logger.info("Create user: " + excelUtility.getCellData("Credentials", i, 0));
                    usersPage.clickOnAddUserBtn();
                    userFormPage.setTxtUserLoginName(excelUtility.getCellData("Credentials", i, 0));
                    userFormPage.setTxtUserFirstName(excelUtility.getCellData("Credentials", i, 1));
                    userFormPage.setTxtUserLastName(excelUtility.getCellData("Credentials", i, 2));
                    userFormPage.setTxtUserEmail(excelUtility.getCellData("Credentials", i, 3));
                    userFormPage.setTxtUserPassword(excelUtility.getCellData("Credentials", i, 4));
                    userFormPage.setTxtConfirmationPassword(excelUtility.getCellData("Credentials", i, 4));
                    userFormPage.clickOnCreate();
                    Assert.assertEquals(userFormPage.getSuccessMessage(), "User " + excelUtility.getCellData("Credentials", i, 0) + " created.");
                    userFormPage.clickOnUsersPage();
                }
            }

            administrationPage.clickOnRolesAndPermissions();

            String path2 = ".\\testData\\TagData.xlsx"; //Taking xl file from testData

            ExcelUtility excelUtility2 = new ExcelUtility(path2); //Creating xlUtility object
            int totalRowCountofRole = excelUtility2.getRowCount("Roles");
            for (int i = 1; i <= totalRowCountofRole; i++) {

                if(!rolesAndPermissionsPage.getRoleList().contains(excelUtility2.getCellData("Roles", i, 0))) {
                    logger.info("Create Role: " + excelUtility2.getCellData("Roles", i, 0));
                    rolesAndPermissionsPage.clickCreateRoleBtn();
                    roleFormPage.setTxtRoleName(excelUtility2.getCellData("Roles", i, 0));

                    roleFormPage.selectAnonymousWorkflow();
                    Thread.sleep(2000);
                    roleFormPage.clickOnRightBtnOfProjectField();
                    if (excelUtility2.getCellData("Roles", i, 1).equalsIgnoreCase("false")) {
                        roleFormPage.uncheckManageProjectTags();
                    }
                    roleFormPage.clickOnRightBtnOfIssueTrackingField();
                    if (excelUtility2.getCellData("Roles", i, 2).equalsIgnoreCase("false")) {
                        roleFormPage.uncheckManageIssueTags();
                    }
                    roleFormPage.clickOnRightBtnOfTimeTrackingField();
                    if (excelUtility2.getCellData("Roles", i, 3).equalsIgnoreCase("false")) {
                        roleFormPage.uncheckManageTimeTags();
                    }
                    roleFormPage.clickOnRightBtnTracker();
                    roleFormPage.clickOnCreateBtn();
                    Assert.assertEquals(rolesAndPermissionsPage.getSuccessMsg(), "Successful creation.");
                }
            }

            headerPage.clickOnLogout();

        } catch (Exception e) {
            logger.error(e);
            Assert.fail();
        }
    }*/


}
