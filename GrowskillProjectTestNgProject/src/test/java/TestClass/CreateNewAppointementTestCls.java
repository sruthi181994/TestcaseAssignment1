package TestClass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import PageClass.CreateNewAppointmentPage;
import Utilities.BaseClass;
import Utilities.ListnersImplementation;

@Listeners(ListnersImplementation.class)
public class CreateNewAppointementTestCls extends BaseClass {
	
	@DataProvider(name= "bookAppointment")
	public Object [] [] dpMethod()
	{
		return new Object [][]
				{
			
			{"30/05/2026" , "Need to show  a Sick doctor"},
			{"31/05/2026" , "Need to show  a BDS doctor"}
				};
	}
	
	@Test(dataProvider="bookAppointment" ,groups="regression" ,retryAnalyzer=Utilities.RetryAnalyser.class,priority=1)
	
	public static void createNewAppointment(String date , String comments ) throws IOException, InterruptedException
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		System.out.println("URL = " + driver.getCurrentUrl());
		System.out.println("Title = " + driver.getTitle());
		
	
		LogInpageTest.executeLogin();
	    WebElement ele = driver.findElement(CreateNewAppointmentPage.Facility());
		Select oselect = new Select(ele);
		oselect.selectByIndex(1);
		driver.findElement(CreateNewAppointmentPage.appDate()).sendKeys(date);
		driver.findElement(CreateNewAppointmentPage.Comment()).sendKeys(comments);
		driver.findElement(CreateNewAppointmentPage.bookAppoinment()).click();
		
		boolean flag1=driver.findElement(CreateNewAppointmentPage.confirmMessage()).isDisplayed();
		boolean flag2 =driver.findElement(CreateNewAppointmentPage.Apptmessage()).isDisplayed();
		
		driver.findElement(CreateNewAppointmentPage.gotoHomePage()).click();
		
		if(flag1==true && flag2==true)
		{
			System.out.println("Test case passed");
		}
		
	}

}
