package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartPage {


	public CartPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}


	WebDriver driver;
	// Define Locators
	@FindBy(xpath = "//a[@data-test='shopping-cart-link']") WebElement Cart_Icon;
	@FindBy(xpath = "//span[@data-test='shopping-cart-badge']") WebElement Cart_Badge;
	@FindBy(xpath = "//span[@data-test='title']") WebElement Page_Title;

	// Add product to cart by name 
	public boolean sauce_AddToCart(String productName) {
		WebDriverWait Jwait = new WebDriverWait(driver, Duration.ofSeconds(10));
		String btnId = "add-to-cart-" + productName.toLowerCase().replace(" ", " -");
		try {
			WebElement addBtn = Jwait.until(ExpectedConditions.elementToBeClickable(By.id(btnId)));
			addBtn.click();
			Jwait.until(ExpectedConditions.visibilityOf(Cart_Badge));
			return true;
		} catch (Exception e) {
			return false;
		}

	}
	public boolean sauce_RemoveFromCart(String productName)  {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		String btnId = "remove-" + productName.toLowerCase().replace(" ", " -");
		System.out.println("Remove button ID: "+btnId);
		try {
			WebElement removeBtn = wait.until(ExpectedConditions.elementToBeClickable(By.id(btnId)));
			removeBtn.click();
			String addBtnId = "add-to-cart-" + productName.toLowerCase().replace(" ", " -");
			wait.until(ExpectedConditions.presenceOfElementLocated(By.id(addBtnId)));
			return true;
		} catch (Exception e) {
			return false;
		}

	}
}
