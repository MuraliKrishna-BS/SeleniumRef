package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.*;

public class SampleTestCase1 {

	public static void main(String[] args) {
				
	
		WebDriver Driver=new ChromeDriver();	 // Lanching the Chrome Browser
		
		Driver.get("https://www.google.co.in/");  // Giving URL for Browser
		System.out.println(Driver.getTitle());
		
		if(Driver.getTitle().equals("Google") ) {
			
			System.out.println("Page Title is Matching correctly");
		}
		else
		{
			System.out.println("Page Title is Mismatching");
		}
		Driver.close();
	}

}
