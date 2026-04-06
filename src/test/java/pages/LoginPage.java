package pages;

import java.time.Duration;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
   WebDriver driver;
   
   public LoginPage(WebDriver driver) {
	   this.driver = driver;
	   PageFactory.initElements(driver, this);
   }
   
// Define Locators Login Page 
   @FindBy(xpath = "//input[@id='user-name']") WebElement Enter_UserName;
   @FindBy(xpath = "//input[@id='password']") WebElement Enter_Password;
   @FindBy(id = "login-button") WebElement Click_LoginBtn;
   @FindBy(xpath = "//h3[contains(@data-test,'error')]") WebElement Error_Message;
   @FindBy(xpath = "//span[@data-test='title']") WebElement Products_Title;
   
// Login Method 
   public boolean sauce_Login(String username, String password)
   {
	  WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(50)) ;
	  
	  mywait.until(ExpectedConditions.visibilityOf(Enter_UserName));
	  Enter_UserName.clear();
	  Enter_UserName.sendKeys(username);
	  Enter_Password.clear();
	  Enter_Password.sendKeys(password);
	  Click_LoginBtn.click();
	   
	  // Check For Successful login Title appears
	  try {
		mywait.until(ExpectedConditions.visibilityOf(Products_Title));
		return true;
	} catch (Exception e) {
		return false;
	}
 }
	   
	// Get Error message For Invalid Login
	  public String getErrorMessage() throws Throwable
	  {
		  WebDriverWait mywait = new WebDriverWait(driver, Duration.ofSeconds(50));
		  mywait.until(ExpectedConditions.visibilityOf(Error_Message));
		  return Error_Message.getText(); 
	  }
	   
   }
