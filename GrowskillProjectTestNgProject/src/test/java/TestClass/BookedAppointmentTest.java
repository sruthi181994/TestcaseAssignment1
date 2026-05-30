package TestClass;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import PageClass.BookedAppointmentPage;
import PageClass.LogInPage;
import Utilities.BaseClass;
import Utilities.ListnersImplementation;


@Listeners(ListnersImplementation.class) 

public class BookedAppointmentTest extends BaseClass {
	
	@Test(dataProvider = "bookAppointment",
	        dataProviderClass = CreateNewAppointementTestCls.class,priority =2 , groups="regression")
	
	public void executeBookedAppointment( String date,
            String comments) throws IOException, InterruptedException
	{
          LogInpageTest.executeLogin();
        
     	CreateNewAppointementTestCls.createNewAppointment(date,comments);
     	
     	
     	
		driver.findElement(BookedAppointmentPage.HamburgerMenu()).click();;
		
		driver.findElement(BookedAppointmentPage.History()).click();
		
		
		List<WebElement> appoinments = driver.findElements(BookedAppointmentPage.panelInfo());
		
		boolean found = false;
		
		for(WebElement appoinment : appoinments)
		{
			String paneldate = appoinment.findElement(BookedAppointmentPage.panelHeading()).getText();
			
			if(paneldate.equals(date))
			{
				

		
		
		String actualfacility =driver.findElement(BookedAppointmentPage.Facility()).getText();
		String actualreadmission =driver.findElement(BookedAppointmentPage.Readmission()).getText();
		String actualProgram =driver.findElement(BookedAppointmentPage.Program()).getText();
		String  comment = driver.findElement(BookedAppointmentPage.Comment()).getText();
		
			
		
		
		Assert.assertNotNull(actualfacility);
		Assert.assertNotNull(actualreadmission);
		Assert.assertNotNull(actualProgram);
		Assert.assertTrue(comment.length() > 0);
	
		
		
		driver.findElement(BookedAppointmentPage.Homepage()).click();
		 found = true;
	      break;
	}
	
}
		Assert.assertTrue(found,"Appointment with date not found: " + date);
	}
}
