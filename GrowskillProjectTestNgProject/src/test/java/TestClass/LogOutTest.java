package TestClass;

import java.io.IOException;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import PageClass.LogInPage;
import PageClass.LogOut;
import Utilities.BaseClass;
import Utilities.ListnersImplementation;



@Listeners(ListnersImplementation.class)

public class LogOutTest extends BaseClass{
	

	
@Test(groups="regression" ,retryAnalyzer= Utilities.RetryAnalyser.class,timeOut=10000)

	public static void executeLogOut() throws IOException, InterruptedException
	{
	    LogInpageTest.executeLogin();
		driver.findElement(LogInPage.HamburgerMenu()).click();
		driver.findElement(LogOut.LogOutbutton()).click();
		
	}
	
}
