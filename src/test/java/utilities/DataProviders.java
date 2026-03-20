package utilities;


import org.testng.annotations.DataProvider;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class DataProviders {


    @DataProvider(name = "Projects And Tags Data")
    public Object[][] getProjectAndTags() throws IOException {
        String path = ".\\testData\\Project_Tags.xlsx";

        ExcelUtility excelUtility = new ExcelUtility(path);
        int totalRowCount = excelUtility.getRowCount("Projects");
        int totalColCount = excelUtility.getCellCount("Projects", 1);

        Object data[][] = new Object[totalRowCount][totalColCount];

        for (int i = 1; i <= totalRowCount; i++) {
            String projectName = excelUtility.getCellData("Projects", i, 0);
            String tagsString = excelUtility.getCellData("Projects", i, 1);

            tagsString = tagsString.replaceAll("\\s*,\\s*", ","); // Remove spaces around commas
            String[] tagsArray = tagsString.split(",");

            data[i - 1][0] = projectName;
            data[i - 1][1] = tagsArray;
        }
        return data;
    }

    @DataProvider(name = "Tag Data for Filtering Projects")
    public Object[][] getTagsAndProjectNameForFilter() throws IOException {
        String path = ".\\testData\\Project_Tags.xlsx";

        ExcelUtility excelUtility = new ExcelUtility(path);
        int totalRowCount = excelUtility.getRowCount("Filter & Test");

        Object data[][] = new Object[totalRowCount][2];

        for (int i = 1; i <= totalRowCount; i++) {

            String tagsString = excelUtility.getCellData("Filter & Test", i, 0);
            String projectName = excelUtility.getCellData("Filter & Test", i, 1);

            String[] tagsArray = tagsString.contains("+") ? tagsString.replaceAll("\\s*,\\s*", "+").split("\\+")
                    : new String[]{tagsString};

            String[] projectsArray = projectName.contains(",") ? projectName.split("\\s*,\\s*")
                    : new String[]{projectName};

            data[i - 1][0] = tagsArray;
            data[i - 1][1] = projectsArray;

        }
        return data;
    }

    public void setActualResultForFilterProject(List<String> projects, int row) throws IOException {
        String path = ".\\testData\\Project_Tags.xlsx";
        ExcelUtility excelUtility = new ExcelUtility(path);

        String projectNames = String.join(", ", projects);
        excelUtility.setCellData("Filter & Test", row, 2, projectNames);

        if (excelUtility.getCellData("Filter & Test", row, 1).equalsIgnoreCase(projectNames)) {
            excelUtility.setCellData("Filter & Test", row, 3, "Pass");
            excelUtility.fillGreenColor("Filter & Test", row, 3);
        } else {
            excelUtility.setCellData("Filter & Test", row, 3, "Fail");
            excelUtility.fillRedColor("Filter & Test", row, 3);
        }


    }

    @DataProvider(name = "Members and roles")
    public Object[][] getMembersAndRoles() throws IOException {
        String path = ".\\testData\\TagData.xlsx";

        ExcelUtility excelUtility = new ExcelUtility(path);

        int rowCount = excelUtility.getRowCount("AssignRoles");

        Object[][] objects = new Object[rowCount][2];

        for (int i = 1; i <= rowCount; i++) {
            String userName = excelUtility.getCellData("AssignRoles", i, 1);
            String userRole = excelUtility.getCellData("AssignRoles", i, 2);

            objects[i - 1][0] = userName;
            objects[i - 1][1] = userRole;
        }

        return objects;
    }

    @DataProvider(name = "Login Data")
    public Object[][] getLoginCredentials() throws IOException {
        String path = ".\\testData\\TagData.xlsx";
        ExcelUtility excelUtility = new ExcelUtility(path);

        int totalRows = excelUtility.getRowCount("Credentials");
        Object[][] objects = new Object[totalRows][2];

        for (int i = 1; i <= totalRows; i++) {
            String userName = excelUtility.getCellData("Credentials", i, 0);
            String userPassword = excelUtility.getCellData("Credentials", i, 4);
            objects[i - 1][0] = userName;
            objects[i - 1][1] = userPassword;
        }
        return objects;
    }

    public void setResultForIssueTagPermission(boolean flag, int rowNumber) throws IOException {
        String path = ".\\testData\\TagData.xlsx";
        ExcelUtility excelUtility = new ExcelUtility(path);
        if (flag) {
            excelUtility.setCellData("AssignRoles", rowNumber, 6, "Yes");
            if (excelUtility.getCellData("AssignRoles", rowNumber, 5).equalsIgnoreCase("Yes")) {
                excelUtility.fillGreenColor("AssignRoles", rowNumber, 6);
            } else {
                excelUtility.fillRedColor("AssignRoles", rowNumber, 6);
            }

        } else {
            excelUtility.setCellData("AssignRoles", rowNumber, 6, "No");
            if (excelUtility.getCellData("AssignRoles", rowNumber, 5).equalsIgnoreCase("No")) {
                excelUtility.fillGreenColor("AssignRoles", rowNumber, 6);
            } else {
                excelUtility.fillRedColor("AssignRoles", rowNumber, 6);
            }
        }
    }

    public void setResultForProjectTagPermission(boolean flag, int rowNumber) throws IOException {
        String path = ".\\testData\\TagData.xlsx";
        ExcelUtility excelUtility = new ExcelUtility(path);
        if (flag) {
            excelUtility.setCellData("AssignRoles", rowNumber, 4, "Yes");
            if (excelUtility.getCellData("AssignRoles", rowNumber, 3).equalsIgnoreCase("Yes")) {
                excelUtility.fillGreenColor("AssignRoles", rowNumber, 4);
            } else {
                excelUtility.fillRedColor("AssignRoles", rowNumber, 4);
            }

        } else {
            excelUtility.setCellData("AssignRoles", rowNumber, 4, "No");
            if (excelUtility.getCellData("AssignRoles", rowNumber, 3).equalsIgnoreCase("No")) {
                excelUtility.fillGreenColor("AssignRoles", rowNumber, 4);
            } else {
                excelUtility.fillRedColor("AssignRoles", rowNumber, 4);
            }
        }
    }

    public void setResultForTimeTagPermission(boolean flag, int rowNumber) throws IOException {
        String path = ".\\testData\\TagData.xlsx";
        ExcelUtility excelUtility = new ExcelUtility(path);
        if (flag) {
            excelUtility.setCellData("AssignRoles", rowNumber, 8, "Yes");
            if (excelUtility.getCellData("AssignRoles", rowNumber, 7).equalsIgnoreCase("Yes")) {
                excelUtility.fillGreenColor("AssignRoles", rowNumber, 8);
            } else {
                excelUtility.fillRedColor("AssignRoles", rowNumber, 8);
            }

        } else {
            excelUtility.setCellData("AssignRoles", rowNumber, 8, "No");
            if (excelUtility.getCellData("AssignRoles", rowNumber, 7).equalsIgnoreCase("No")) {
                excelUtility.fillGreenColor("AssignRoles", rowNumber, 8);
            } else {
                excelUtility.fillRedColor("AssignRoles", rowNumber, 8);
            }
        }
    }

    @DataProvider(name = "issues's tags")
    public Object[] getIssueTags() throws IOException {
        String path = ".\\testData\\Issue_Tables.xlsx";
        ExcelUtility excelUtility = new ExcelUtility(path);
        int rowCount = excelUtility.getRowCount("Filter Data");
        Object[][] objects = new Object[rowCount][2];

        for (int i = 1; i <= rowCount; i++) {
            objects[i - 1][0] = excelUtility.getCellData("Filter Data", i, 0);
            objects[i - 1][1] = excelUtility.getCellData("Filter Data", i, 1);
        }
        return objects;
    }


    public void setActualOutputAndResultForIssueFilter(List<String> subjectList, int rowNumber) throws IOException {
        String path = ".\\testData\\Issue_Tables.xlsx";
        ExcelUtility excelUtility = new ExcelUtility(path);

        String subject = String.join(", ", subjectList);
        excelUtility.setCellData("Filter Data", rowNumber, 2, subject);

        if (excelUtility.getCellData("Filter Data", rowNumber, 1).equalsIgnoreCase(subject)) {
            excelUtility.setCellData("Filter Data", rowNumber, 3, "Pass");
            excelUtility.fillGreenColor("Filter Data", rowNumber, 3);
        } else {
            excelUtility.setCellData("Filter Data", rowNumber, 3, "Fail");
            excelUtility.fillRedColor("Filter Data", rowNumber, 3);
        }
    }
}
