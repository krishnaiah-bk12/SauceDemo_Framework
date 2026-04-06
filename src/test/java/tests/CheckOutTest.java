package tests;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.CheckOutPage;
import pages.LoginPage;
import utils.ExcelFileUtil;

public class CheckOutTest extends BaseTest{
	
	String inputpath = "./DataTables/SauceData.xlsx";
	String outputpath = "./DataTables/SauceRes.xlsx";
	
	
	@Test(enabled = true)
	public void CheckOut_Test() throws Throwable {
		LoginPage login = new LoginPage(driver);
		login.sauce_Login(
				conpro.getProperty("Username"),
				conpro.getProperty("Password"));
		
		
		// Add a product to cart before checkout 
		CartPage cart = new CartPage(driver);
		cart.sauce_AddToCart("sauce-labs-backpack");
		driver.findElement(By.className("shopping_cart_link")).click();
		
		CheckOutPage checkout = new CheckOutPage(driver);
		ExcelFileUtil xl = new ExcelFileUtil(inputpath);
		
		int rc = xl.rowCount("CheckoutData");
		Reporter.log("No of rows in CheckoutData sheet: "+ rc,true);
		
		for( int i=1;i<=rc;i++) {
			String firstName = xl.getCellData("CheckoutData", i, 0);
			String lastName = xl.getCellData("CheckoutData", i, 1);
			String pCode = xl.getCellData("CheckoutData", i, 2);
			
			boolean  res = checkout.sauce_CheckOut(firstName, lastName, pCode);
			
			if(res) {
				xl.setCelldata("CheckoutData", i, 3, "Pass", outputpath);
				Reporter.log("PASS - Checkout for: " + firstName + " " + lastName, true);
			}
			else {
				xl.setCelldata("CheckoutData", i, 3, "Fail", outputpath);
				Reporter.log("Fail - Checkout for: " + firstName + " " + lastName, true);
			}
			driver.get("https://www.saucedemo.com");
			login.sauce_Login(conpro.getProperty("Username"), conpro.getProperty("Password"));
			cart.sauce_AddToCart("sauce-labs-backpack");
			driver.findElement(By.className("shopping_cart_link")).click();
		}
		
		
		
		
	}

}
