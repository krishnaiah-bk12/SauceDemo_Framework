package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {
	
    WebDriver driver;
   //Define Locators
    @FindBy(xpath = "//span[@data-test='title']") WebElement Page_Title;
    @FindBy(xpath = "//select[@data-test='product-sort-container']") WebElement Sort_Dropdown;
    @FindBy(css = ".inventory_item_name") List<WebElement> Product_Names;
    @FindBy(xpath = "//div[@class='inventory_item_price'][1]") List<WebElement> Product_Prices;
    
    public ProductsPage(WebDriver driver) {
    	this.driver = driver;
    	PageFactory.initElements(driver, this);
    }

    
   // Sort Products and Return first product name
    public String sauce_SortProducts(String sortOption) {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	try {
			wait.until(ExpectedConditions.visibilityOf(Sort_Dropdown));
			Select sort = new Select(Sort_Dropdown);
			sort.selectByVisibleText(sortOption);
			Thread.sleep(1000);
			wait.until(ExpectedConditions.visibilityOfAllElements(Product_Names));
			String firstName = Product_Names.get(0).getText();
			System.out.println("First product after sort: " + firstName);
			return firstName;
			
		} catch (Exception e) {
			System.out.println("Sort error: " + e.getMessage());
			return "";
		}	
    	
    }
  // Get Products Page Title 
    public boolean isOnProductsPage() {
    	WebDriverWait Jwait = new WebDriverWait(driver, Duration.ofSeconds(10));
    	try {
			Jwait.until(ExpectedConditions.visibilityOf(Page_Title));
			return Page_Title.getText().equalsIgnoreCase("Products");
		} catch (Exception e) {
			return false;
		}
		
    }


}
