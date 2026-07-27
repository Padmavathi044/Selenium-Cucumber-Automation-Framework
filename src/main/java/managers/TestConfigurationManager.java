package managers;

import java.util.Map;

import config.configReader;
import utilities.ExcelUtil;

public class TestConfigurationManager {

    private static final String FILE_PATH =
            configReader.getProperty("configExcelPath");

    private static final String SHEET_NAME = "Configuration";

    public static String getConfiguration(String key) {

        ExcelUtil.loadExcel(FILE_PATH, SHEET_NAME);

        Map<String, String> configData =
                ExcelUtil.getRowData("CONFIG");

        return configData.get(key);

    }

}