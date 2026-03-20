package pageObjects;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class TagConfigurationPage extends BasePage {

    @FindBy(xpath = "//h2[1]")
    WebElement tagsPluginHeading;

    @FindBy(xpath = "//a[@id='tab-general']")
    WebElement generalTab;

    @FindBy(xpath = "//a[@id='tab-issue']")
    WebElement issueTab;

    @FindBy(css = "div[id='tab-content-issue'] span[class='items']")
    WebElement issueTabPagination;

    @FindBy(xpath = "//div[@id='tab-content-issue']//span//a[.='Next »']")
    WebElement issueTabNextBtn;

    @FindBy(xpath = "//a[@id='tab-time_entry']")
    WebElement timeEntryTab;

    @FindBy(css = "div[id='tab-content-time_entry'] span[class='items']")
    WebElement timeTabPagination;

    @FindBy(xpath = "//div[@id='tab-content-time_entry']//span//a[.='Next »']")
    WebElement timeTabNextBtn;

    @FindBy(xpath = "//a[@id='tab-project']")
    WebElement projectTab;

    @FindBy(css = "div[id='tab-content-project'] span[class='items']")
    WebElement projectTabPagination;

    @FindBy(xpath = "//div[@id='tab-content-project']//span//a[.='Next »']")
    WebElement projectTabNextBtn;


    @FindBy(xpath = "//div[@id='flash_notice']")
    WebElement flashMessage;

    @FindBy(xpath = "//button[@id='confirm-delete']")
    WebElement confirmDeleteBTn;

    public TagConfigurationPage(WebDriver driver) {
        super(driver);
    }

    private By xPathOfIssueTagEdit(String iTag) {
        return By.xpath("//div[@id='tab-content-issue']//tbody//tr//td[2]//span[text()='" + iTag + "']/ancestor::tr//td[3]//a[text()='Edit']");
    }

    private By xpathOfIssueTagDelete(String iTag) {
        return By.xpath("//div[@id='tab-content-issue']//tbody//tr//td[2]//span[text()='" + iTag + "']/ancestor::tr//td[3]//a[text()='Delete']");
    }

    private By xPathOfProjectTagEdit(String pTag) {
        return By.xpath("//div[@id='tab-content-project']//tbody//tr//td[2]//span[text()='" + pTag + "']/ancestor::tr//td[3]//a[text()='Edit']");
    }

    private By xpathOfProjectTagDelete(String pTag) {
        return By.xpath("//div[@id='tab-content-project']//tbody//tr//td[2]//span[text()='" + pTag + "']/ancestor::tr//td[3]//a[text()='Delete']");
    }

    private By xPathOfTimeTagEdit(String tTag) {
        return By.xpath("//div[@id='tab-content-time_entry']//tbody//tr//td[2]//span[text()='" + tTag + "']/ancestor::tr//td[3]//a[text()='Edit']");
    }

    private By xpathOfTimeTagDelete(String tTag) {
        return By.xpath("//div[@id='tab-content-time_entry']//tbody//tr//td[2]//span[text()='" + tTag + "']/ancestor::tr//td[3]//a[text()='Delete']");
    }

    public String getTagsPluginHeadingText() {
        return this.tagsPluginHeading.getText().trim();
    }

    public void clickOnGeneralTab() {
        this.generalTab.click();
    }

    public void clickOnIssueTab() {
        this.issueTab.click();
    }

    public void clickOnTimeEntryTab() {
        this.timeEntryTab.click();
    }

    public void clickOnProjectTab() {
        this.projectTab.click();
    }


    public List<String> getTagsListOfIssueTab() {
        List<String> listOfIssueTags = new ArrayList<>();
        while (true) {
            List<WebElement> tagElements = driver.findElements(
                    By.xpath("//div[@id='tab-content-issue']//tbody//tr//td[2]//span"));

            String pagination = this.issueTabPagination.getText();
            pagination = pagination.replace("(", "").replace(")", "");

            String[] parts = pagination.split("/");
            String range = parts[0];
            String total = parts[1];

            String[] rangeParts = range.split("-");

            int end = Integer.parseInt(rangeParts[1].trim());
            int totalItems = Integer.parseInt(total.trim());

            for (WebElement tag : tagElements) {
                listOfIssueTags.add(tag.getText());
            }
            if (end >= totalItems) {
                break;
            }
            driver.findElement(By.partialLinkText("Next")).click();
            //issueTabNextBtn.click();
        }
        return listOfIssueTags;
    }


    public void clickOnEditIconOfIssueTag(String issueTagName) {
        boolean isFound = false;
        while (true) {
            try {
                WebElement editBtn = driver.findElement(xPathOfIssueTagEdit(issueTagName));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", editBtn);
                editBtn.click();
                isFound = true;
                break;
            } catch (NoSuchElementException e) {
                //WebElement nextButton = driver.findElement(By.xpath("//div[@id='tab-content-project']//span//a[.='Next »']"));
                if (!this.issueTabNextBtn.isDisplayed() || this.issueTabNextBtn.getAttribute("class").contains("disabled")) {
                    break;
                }
                //this.issueTabNextBtn.click();
                driver.findElement(By.partialLinkText("Next")).click();
                try {
                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait.wait(1000);
                } catch (InterruptedException ex) {
                    throw new RuntimeException(ex);
                }

            }
        }
        if (!isFound) {
            throw new NoSuchElementException("Project tag '" + issueTagName + "' not found in any pagination page.");
        }
    }

    public void clickOnDeleteBtnIssueTag(String issueTagName) {
        boolean isFound = false;
        while (true) {
            try {
                WebElement deleteButton = driver.findElement(xpathOfIssueTagDelete(issueTagName));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", deleteButton);
                deleteButton.click();
                isFound = true;
                break;
            } catch (Exception e) {
                if (!this.issueTabNextBtn.isDisplayed() || this.issueTabNextBtn.getAttribute("class").contains("disabled")) {
                    break;
                }
                //this.issueTabNextBtn.click();
                driver.findElement(By.partialLinkText("Next")).click();

                try {
                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait.wait(1000);
                } catch (InterruptedException ex) {
                    throw new RuntimeException(ex);
                }
            }
        }
        if (!isFound) {
            throw new NoSuchElementException("Project tag '" + issueTagName + "' not found in any pagination page.");
        }
    }


    public List<String> getTagsListOfProjectTab() {
        List<String> listOfProjectTags = new ArrayList<>();

        while (true) {
            List<WebElement> tagElements = driver.findElements(
                    By.xpath("//div[@id='tab-content-project']//tbody//tr//td[2]//span"));

            String pagination = this.projectTabPagination.getText();
            pagination = pagination.replace("(", "").replace(")", "");

            String[] parts = pagination.split("/");
            String range = parts[0];
            String total = parts[1];

            String[] rangeParts = range.split("-");

            int end = Integer.parseInt(rangeParts[1].trim());
            int totalItems = Integer.parseInt(total.trim());

            for (WebElement tag : tagElements) {
                listOfProjectTags.add(tag.getText());
            }

            if (end >= totalItems) {
                break; // Exit loop when all tags collected
            }

            driver.findElement(By.partialLinkText("Next")).click();

        }

        return listOfProjectTags;
    }

    public String getMessage() {
        try {
            return this.flashMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public void clickOnPageNumber(String number) {
        try {
            driver.findElement(By.linkText(number)).click();
        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }

    public void clickOnEditIconOfProjectTag(String projectTagName) {
        boolean isFound = false;
        while (true) {
            try {
                WebElement editBtn = driver.findElement(xPathOfProjectTagEdit(projectTagName));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", editBtn);
                editBtn.click();
                isFound = true;
                break;
            } catch (NoSuchElementException e) {

                if (!this.projectTabNextBtn.isDisplayed() || this.projectTabNextBtn.getAttribute("class").contains("disabled")) {
                    break;
                }
                driver.findElement(By.partialLinkText("Next")).click();
                try {
                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait.wait(1000);
                } catch (InterruptedException ex) {
                    throw new RuntimeException(ex);
                }

            }
        }
        if (!isFound) {
            throw new NoSuchElementException("Project tag '" + projectTagName + "' not found in any pagination page.");
        }
    }

    public void clickOnDeleteBtnProjectTag(String projectTagName) {
        boolean isFound = false;
        while (true) {
            try {
                WebElement deleteButton = driver.findElement(xpathOfProjectTagDelete(projectTagName));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", deleteButton);
                deleteButton.click();
                isFound = true;
                break;
            } catch (Exception e) {
                if (!this.projectTabNextBtn.isDisplayed() || this.projectTabNextBtn.getAttribute("class").contains("disabled")) {
                    break;
                }
                //this.projectTabNextBtn.click();
                driver.findElement(By.partialLinkText("Next")).click();


                try {
                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait.wait(1000);
                } catch (InterruptedException ex) {
                    throw new RuntimeException(ex);
                }
            }
        }
        if (!isFound) {
            throw new NoSuchElementException("Project tag '" + projectTagName + "' not found in any pagination page.");
        }
    }

    public void clickOnConfirmDeleteBtn() {
        this.confirmDeleteBTn.click();
    }


    public List<String> getTagsListOfTimeEntryTab() {
        List<String> listOfTimeTags = new ArrayList<>();
        //WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        while (true) {
            List<WebElement> tagElements = driver.findElements(
                    By.xpath("//div[@id='tab-content-time_entry']//tbody//tr//td[2]//span"));

            String pagination = this.timeTabPagination.getText();
            pagination = pagination.replace("(", "").replace(")", "");

            String[] parts = pagination.split("/");
            String range = parts[0];
            String total = parts[1];

            String[] rangeParts = range.split("-");

            int end = Integer.parseInt(rangeParts[1].trim());
            int totalItems = Integer.parseInt(total.trim());

            for (WebElement tag : tagElements) {
                listOfTimeTags.add(tag.getText());
            }

            if (end >= totalItems) {
                break; // Exit loop when all tags collected
            }

            // Step 4: Click on "Next" button
          /*  WebElement nextButton = driver.findElement(By.xpath("//div[@id='tab-content-project']//span//a[.='Next »']")); // <- Update this!
            nextButton.click();*/
            //projectTabNextBtn.click();
            driver.findElement(By.partialLinkText("Next")).click();

        }

        return listOfTimeTags;
    }

    public void clickOnEditIconOfTimeTag(String timeTagName) {
        boolean isFound = false;
        while (true) {
            try {
                WebElement editBtn = driver.findElement(xPathOfTimeTagEdit(timeTagName));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", editBtn);
                editBtn.click();
                isFound = true;
                break;
            } catch (NoSuchElementException e) {
                //WebElement nextButton = driver.findElement(By.xpath("//div[@id='tab-content-project']//span//a[.='Next »']"));
                if (!this.timeTabNextBtn.isDisplayed() || this.timeTabNextBtn.getAttribute("class").contains("disabled")) {
                    break;
                }
                //this.projectTabNextBtn.click();
                driver.findElement(By.partialLinkText("Next")).click();
                try {
                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait.wait(1000);
                } catch (InterruptedException ex) {
                    throw new RuntimeException(ex);
                }

            }
        }
        if (!isFound) {
            throw new NoSuchElementException("Project tag '" + timeTagName + "' not found in any pagination page.");
        }
    }

    public void clickOnDeleteBtnTimeTag(String timeTagName) {
        boolean isFound = false;
        while (true) {
            try {
                WebElement deleteButton = driver.findElement(xpathOfTimeTagDelete(timeTagName));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", deleteButton);
                deleteButton.click();
                isFound = true;
                break;
            } catch (Exception e) {
                if (!this.timeTabNextBtn.isDisplayed() || this.timeTabNextBtn.getAttribute("class").contains("disabled")) {
                    break;
                }
                //this.projectTabNextBtn.click();
                driver.findElement(By.partialLinkText("Next")).click();


                try {
                    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                    wait.wait(1000);
                } catch (InterruptedException ex) {
                    throw new RuntimeException(ex);
                }
            }
        }
        if (!isFound) {
            throw new NoSuchElementException("Project tag '" + timeTagName + "' not found in any pagination page.");
        }
    }
}
