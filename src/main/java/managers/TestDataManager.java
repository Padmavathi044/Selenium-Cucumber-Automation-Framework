package managers;

import java.util.Map;

import config.configReader;
import utilities.ExcelUtil;

public class TestDataManager {

    private static final String FILE_PATH =
            configReader.getProperty("testDataPath");

    // Returns the complete row as a Map
    public static Map<String, String> getTestData(String sheetName, String testCaseId) {

        ExcelUtil.loadExcel(FILE_PATH, sheetName);

        return ExcelUtil.getRowData(testCaseId);
    }

    // Returns a single cell value
    public static String getData(String sheetName,
                                 String testCaseId,
                                 String columnName) {

        return getTestData(sheetName, testCaseId).get(columnName);
    }

}