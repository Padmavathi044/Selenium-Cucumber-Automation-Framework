package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

    private static Workbook workbook;
    private static Sheet sheet;

    // Load Excel Workbook and Sheet
    public static void loadExcel(String filePath, String sheetName) {

        try {

            FileInputStream fis = new FileInputStream(filePath);

            workbook = new XSSFWorkbook(fis);

            sheet = workbook.getSheet(sheetName);

        }

        catch (IOException e) {

            e.printStackTrace();

        }

    }

    // Get Total Rows
    public static int getRowCount() {

        return sheet.getLastRowNum();

    }

    // Get Total Columns
    public static int getColumnCount() {

        Row row = sheet.getRow(0);

        return row.getLastCellNum();

    }

    // Read Cell Data
    public static String getCellData(int rowNum, int colNum) {

        DataFormatter formatter = new DataFormatter();

        return formatter.formatCellValue(

                sheet.getRow(rowNum).getCell(colNum));

    }

    // Read Entire Row using TestCaseID
    public static Map<String, String> getRowData(String testCaseId) {

        Map<String, String> data = new HashMap<>();

        Row headerRow = sheet.getRow(0);

        for (int i = 1; i <= getRowCount(); i++) {

            Row row = sheet.getRow(i);

            if (row.getCell(0).getStringCellValue().equalsIgnoreCase(testCaseId)) {

                for (int j = 0; j < getColumnCount(); j++) {

                    String key = headerRow.getCell(j).getStringCellValue();

                    String value = getCellData(i, j);

                    data.put(key, value);

                }

                break;

            }

        }

        return data;

    }

}