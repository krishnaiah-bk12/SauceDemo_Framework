package tests;

import org.testng.Reporter;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.ExcelFileUtil;

public class LoginTest extends BaseTest{

	String inputpath = "./DataTables/SauceData.xlsx";
	String outputpath = "./DataTables/SauceRes.xlsx";
	
	@Test(enabled = true)
	public void Login_Test() throws Throwable {
		LoginPage login = new LoginPage(driver);
		ExcelFileUtil xl = new ExcelFileUtil(inputpath);
		
		int rc = xl.rowCount("LoginData");
		Reporter.log("No of rows in loginData Sheet: "+ rc, true);
		
		for(int i=1;i<=rc;i++) {
			
			String username = xl.getCellData("LoginData", i, 0);
			String password = xl.getCellData("LoginData", i, 1);
			String expectedResult = xl.getCellData("LoginData", i, 2);
			
			boolean res = login.sauce_Login(username, password);
			
			// For Invalid Login Rows
			boolean passed;
			if(expectedResult.equalsIgnoreCase("Pass")) {
				passed = res; // we expected login to be succeeded
			}
			else {
				passed = !res; // Expected Login to Fail
			}
			if(passed) {
				xl.setCelldata("LoginData", i, 3, "Pass", outputpath);
				Reporter.log("PASS - Username: " + username,true);
			}
			else {
				xl.setCelldata("LoginData", i, 3, "Fail", outputpath);
				Reporter.log("FAIL - Username: " + username,true);
			}
			// Navigate back to login page
			driver.get(conpro.getProperty("Url"));
		}
		
	}
	
	
	
}
