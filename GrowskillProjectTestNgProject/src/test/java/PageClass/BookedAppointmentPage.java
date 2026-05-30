package PageClass;

import org.openqa.selenium.By;

public class BookedAppointmentPage {
	
	public static By HamburgerMenu()
	{
		return By.xpath("//*[@id='menu-toggle']");
		
	}
	
	public static By History()
	{
		return By.xpath("//*[@href='history.php#history']");
	}
	
	public static By panelInfo()
	{
		return By.xpath("//*[@class='panel panel-info']");
	}
	
	public static By panelHeading()
	{
		return By.xpath("//*[@class='panel-heading']");
	}
	
	public static By Facility()
	{
		return (By.xpath("//*[@id='facility']"));
	}
	
	public static By Readmission()
	{
		return(By.xpath("//*[@id='hospital_readmission']"));
	}
	
	public static By Program()
	{
		return(By.xpath("//*[@id='program']"));
	}
	
	
	public static By Comment()
	{
		return(By.id("comment"));
	}
	
	public static By Homepage()
	{
		return(By.xpath("//*[text()='Go to Homepage']"));
	}

}
