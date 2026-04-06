package base;

import java.io.FileInputStream;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;



public class BaseTest {

	
	public static WebDriver driver;
	public static Properties conpro;
	@BeforeMethod
	public void setUp() throws Throwable, Throwable
	{
		conpro = new Properties();
		conpro.load(new FileInputStream("./PropertyFile/Environment.properties"));
		if(conpro.getProperty("Browser").equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get(conpro.getProperty("Url"));
		}
		else if(conpro.getProperty("Browser").equalsIgnoreCase("firefox"))
		{
			driver = new FirefoxDriver();
			driver.manage().window().maximize();
			driver.get(conpro.getProperty("Url"));
		}
		else
			{
				try {
					throw new IllegalArgumentException("Browser value is not matching");
				} catch (IllegalArgumentException e) {
					Reporter.log(e.getMessage(),true);
				}
			}
	}
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
}


