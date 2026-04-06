package pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Reporter;

public class CheckOutPage {

	public CheckOutPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	WebDriver driver;
	// Define locators 
	@FindBy(id = "checkout") WebElement Click_CheckOutBtn;
	@FindBy(xpath = "//input[@id='first-name']") WebElement Enter_FirstName;
	@FindBy(xpath = "//input[@id='last-name']") WebElement Enter_LastName;
	@FindBy(id = "postal-code") WebElement Enter_PCode;
	@FindBy(id = "continue") WebElement Click_ContinueBtn;
	@FindBy(id = "finish") WebElement Click_FinishBtn;
	@FindBy(css = ".complete-header") WebElement Success_Header;
	@FindBy(css = "[data-test='error']") WebElement Error_Message;

	public boolean sauce_CheckOut(String firstName, String lastName, String pCode)
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(Click_CheckOutBtn));
		Click_CheckOutBtn.click();

		wait.until(ExpectedConditions.visibilityOf(Enter_FirstName));
		Enter_FirstName.clear();
		Enter_FirstName.sendKeys(firstName);

		Enter_LastName.clear();
		Enter_LastName.sendKeys(lastName);

		Enter_PCode.clear();
		Enter_PCode.sendKeys(pCode);

		wait.until(ExpectedConditions.elementToBeClickable(Click_ContinueBtn));
		Click_ContinueBtn.click();
		
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Click_FinishBtn);
		wait.until(ExpectedConditions.elementToBeClickable(Click_FinishBtn));
		Click_FinishBtn.click();

		try {
			wait.until(ExpectedConditions.visibilityOf(Success_Header));
			return Success_Header.getText().equalsIgnoreCase("Thank you for your order!");
		} catch (Exception e) {
			Reporter.log("Checkout error at step: " + e.getMessage(), true);
			System.out.println("CHECKOUT ERROR: " + e.getMessage());
			return false;
		}




	}



}
