package tests;

import org.testng.Reporter;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.LoginPage;
import utils.ExcelFileUtil;

public class CartTest extends BaseTest {
	
	String inputpath = "./DataTables/SauceData.xlsx";
	String outputpath = "./DataTables/SauceRes.xlsx";
	
	@Test(enabled = true)
	public void Cart_Test() throws Throwable {
		// Login 
		LoginPage login = new LoginPage(driver);
		login.sauce_Login(
				conpro.getProperty("Username"),
				conpro.getProperty("Password"));

		CartPage cart = new CartPage(driver);
		ExcelFileUtil xl = new ExcelFileUtil(inputpath);

		int rc = xl.rowCount("CartData");
		Reporter.log("No of rows in CartData sheet: "+ rc,true);
		
		for(int i=1;i<=rc;i++) {
			
			String productName = xl.getCellData("CartData", i, 0);
			String action = xl.getCellData("CartData", i, 1); // add or remove
			
			boolean res = false;
			
			if(action.equalsIgnoreCase("add")) {
				res = cart.sauce_AddToCart(productName);
			}
			else if (action.equalsIgnoreCase("remove")) {
				res = cart.sauce_RemoveFromCart(productName);
			
			}
			if (res) {
				xl.setCelldata("CartData", i, 2, "Pass", outputpath);
				Reporter.log("PASS - Product: " + productName + " | Action: " + action, true);
			}
			else {
				xl.setCelldata("CartData", i, 2, "Fail", outputpath);
				Reporter.log("FAIL - Product: " + productName + " | Action: " + action, true);
			}
			
		}
		
		
		
	}

	
	}
	
	
	
	
	
	
	

