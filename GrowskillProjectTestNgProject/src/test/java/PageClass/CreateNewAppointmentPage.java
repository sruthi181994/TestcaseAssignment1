package PageClass;

import org.openqa.selenium.By;

public class CreateNewAppointmentPage {
	
	public  static By Facility()
	{
	
	return (By.xpath("//*[@id='combo_facility']"));
	}
	
	public static By appDate()
	{
		return (By.cssSelector("#txt_visit_date"));
	}
	
	public static By Comment()
	{
		return (By.cssSelector("#txt_comment"));
	}
	
	public static By bookAppoinment()
	{
		return (By.xpath("//*[@id='btn-book-appointment']"));
	}
	
	public static By Apptmessage()
	{
		return(By.xpath("//*[contains(text(),'Confirmation')]"));
		
		
	}
	
	public static By confirmMessage()
	{
		
		return (By.xpath("//p[contains(text(),'Please be informed')]"));
	}

	public static By gotoHomePage()
	{
		return (By.xpath("//*[@class='btn btn-default']"));
	}
}
