package Utilities;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

public class BaseClass {
	
	public static WebDriver driver;
	
	

	@BeforeMethod(alwaysRun=true)
	
	public void LaunchBrowser() throws Exception
	
	
	{
		
		ChromeOptions opt = new ChromeOptions();
		opt.addArguments("--disable-notifications");
		opt.addArguments("--disable-password-generation");
		opt.addArguments("--incognito");
		
		String browser = FetchDatafromProperty.getDatafromProperty().getProperty("browser");
		String url = FetchDatafromProperty.getDatafromProperty().getProperty("url");
		
		if(browser.equalsIgnoreCase("chrome"))
		{
			driver = new ChromeDriver(opt);
			driver.get(url);
			driver.manage().window().maximize();
			
		}
		
		if(browser.equalsIgnoreCase("edge"))
		{
			driver = new EdgeDriver();
			driver.get(url);
			driver.manage().window().maximize();
			
			
		}
	}
	
		public static void scrollDown()
		{
			JavascriptExecutor js = (JavascriptExecutor)driver;
			js.executeScript("window.scrollBy(0,200)", "");
			
		}
		
		public static void acceptAlert()
		{
			driver.switchTo().alert().accept();
		}
		
		@AfterMethod(alwaysRun=true)
		
		public void closeBrowser()
		{
			driver.quit();
		}
	}
	
	
	


