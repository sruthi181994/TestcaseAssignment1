package TestClass;

import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import PageClass.LogInPage;
import Utilities.BaseClass;
import Utilities.FetchDatafromExcel;
import Utilities.ListnersImplementation;


@Listeners(ListnersImplementation.class)
public class LogInpageTest extends BaseClass {
	
	@Test(priority=0,groups= "regression")
	
	public static void executeLogin() throws IOException, InterruptedException
	{
		
		
		driver.findElement(LogInPage.HamburgerMenu()).click();
		
	
			
		driver.findElement(LogInPage.Login()).click();
		driver.findElement(LogInPage.Username()).sendKeys(FetchDatafromExcel.getLoginDetails(1, 0));
		driver.findElement(LogInPage.Password()).sendKeys(FetchDatafromExcel.getLoginDetails(1, 1));
		driver.findElement(LogInPage.submit()).click();
		Thread.sleep(3000);
		
		
		
	}
	
	

}
