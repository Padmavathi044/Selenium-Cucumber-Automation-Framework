package runner;

import org.junit.Test;

import utilities.ExcelUtil;

public class ExcelTest {
	 @Test
	    public void readExcel() {

	        ExcelUtil.loadExcel("resources/testData/LoginData.xlsx", "Login");

	        String username = ExcelUtil.getCellData(1, 0);
	        String password = ExcelUtil.getCellData(1, 1);

	        System.out.println(username);
	        System.out.println(password);

	        ExcelUtil.closeExcel();
	    }

}
