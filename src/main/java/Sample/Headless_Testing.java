package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.*;

public class Headless_Testing {

	public static void main(String[] args) {
		
		ChromeOptions Opt = new ChromeOptions();
		Opt.addArguments("--headless=new");
	
		WebDriver Driver=new ChromeDriver(Opt);	 // Lanching the Chrome Browser
		
		Driver.get("https://www.google.co.in/");  // Giving URL for Browser
		System.out.println(Driver.getTitle());
		
		if(Driver.getTitle().equals("Google") ) {
			
			System.out.println("Page Title is Matching correctly");
		}
		else
		{
			System.out.println("Page Title is Mismatching");
		}
		//Driver.close();
	}

}
