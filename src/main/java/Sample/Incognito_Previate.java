package Sample;

import java.util.Collections;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Incognito_Previate {

	public static void main(String[] args) {
		
		ChromeOptions ChOpt= new ChromeOptions();
		ChOpt.addArguments("--Incognito");
		
		WebDriver Driver=new ChromeDriver(ChOpt);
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
