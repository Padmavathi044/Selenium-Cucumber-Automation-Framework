package managers;

import java.util.Map;

import config.configReader;
import utilities.ExcelUtil;

public class TestCaseManager {

    private static final String FILE_PATH =
            configReader.getProperty("testCasePath");

    private static final String SHEET_NAME = "Execution";

    public static boolean isExecutable(String testCaseId) {

        ExcelUtil.loadExcel(FILE_PATH, SHEET_NAME);

        Map<String, String> testCaseData =
                ExcelUtil.getRowData(testCaseId);

        String executeFlag = testCaseData.get("Execute");

        return executeFlag != null &&
               executeFlag.equalsIgnoreCase("Y");

    }

}