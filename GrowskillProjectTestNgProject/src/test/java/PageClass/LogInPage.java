package PageClass;

import org.openqa.selenium.By;

public class LogInPage {
	
	public static By HamburgerMenu()
	{
		return By.xpath("//*[@id='menu-toggle']");
		
	}
	
	public static By Login()
	{
		return By.xpath("//a[contains(text(),'Login')]");
	}
	
	
	public static By Username()
	{
		return By.xpath("//*[@id='txt-username']");
	}
	
	public static By Password()
	{
		
		return By.xpath("//*[@id='txt-password']");
	}
	
	public static By submit()
	{
		
		return By.xpath("//*[@id='btn-login']");
	}
	

}
