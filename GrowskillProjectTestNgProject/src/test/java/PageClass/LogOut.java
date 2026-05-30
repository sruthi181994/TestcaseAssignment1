package PageClass;

import org.openqa.selenium.By;
import org.testng.annotations.Test;



public class LogOut {
	
	public static By LogOutbutton()
	{
		return By.xpath("//*[text()='Logout']");
	}

}
