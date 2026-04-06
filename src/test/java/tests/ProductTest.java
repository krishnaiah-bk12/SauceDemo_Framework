package tests;
import org.testng.Reporter;
import org.testng.annotations.Test;
import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;
import utils.ExcelFileUtil;

public class ProductTest extends BaseTest {

	String inputpath = "./DataTables/SauceData.xlsx";
	String outputpath = "./DataTables/SauceRes.xlsx";

	@Test(enabled = true) 
	public void Product_Sort_Test() throws Throwable {
		//Login 
		LoginPage login = new LoginPage(driver);
		login.sauce_Login(
				conpro.getProperty("Username"),
				conpro.getProperty("Password"));

		ProductsPage products = new ProductsPage(driver);
		ExcelFileUtil xl = new ExcelFileUtil(inputpath);

		int rc = xl.rowCount("ProductData");
		Reporter.log("No of rows in ProductData sheet: "+ rc,true);

		for(int i=1;i<=rc;i++) {
			String sortOption = xl.getCellData("ProductData", i, 0);
			String expectedFirstProduct = xl.getCellData("ProductData", i, 1);

			String actualFirstProduct = products.sauce_SortProducts(sortOption);
            
			if(actualFirstProduct.equalsIgnoreCase(expectedFirstProduct)) {
				xl.setCelldata("ProductData", i, 2, "Pass", outputpath);
				Reporter.log("PASS - Sort: " + sortOption + " | First Product: " + actualFirstProduct, true);
			}
			else {
				xl.setCelldata("ProductData", i, 2, "Fail", outputpath);
				Reporter.log("FAIL - Sort: " + sortOption +
						" | Expected: " +expectedFirstProduct +
						" | actual: " + actualFirstProduct, true);
			}
		}
	}
}
