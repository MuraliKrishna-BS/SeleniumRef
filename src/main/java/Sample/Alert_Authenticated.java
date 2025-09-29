package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.*;

public class Alert_Authenticated {

	public static void main(String[] args) {
		
		WebDriver Driver=new ChromeDriver();
		Driver.manage().window().maximize();
		
		//url
		//Driver.get("https://the-internet.herokuapp.com/basic_auth");
		
		String Username="admin", Password="admin";
		
		//URL after adding username & password
		Driver.get("https://"+Username+":"+Password+"@the-internet.herokuapp.com/basic_auth");
		
	
	}

}
