package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

import org.openqa.selenium.*;

public class Locating_Element1 {

	public static void main(String[] args) {
		
		WebDriver Driver= new ChromeDriver();
		//Driver.get("https://www.google.com/");
		Driver.get("https://www.opencart.com/index.php?route=common/home");
		
		
		
		//Driver.findElement(By.name("q")).sendKeys("GMail Loign");// Example by Name for Google
		//Driver.findElement(By.name("btnK")).click();
		
	//	Driver.findElement(By.linkText("Features")).click();///opencart
			//Driver.findElement(By.linkText("Gmail")).click();//Google
			
			//Driver.findElement(By.partialLinkText("mail")).click();//Google
		
		
		//Class Name
int nav=	Driver.findElements(By.className("navbar navbar-default navbar-fixed-top")).size();

System.out.println("No. of Elements present: "+nav);

//int nav=	Driver.findElements(By.tagName("a")).size();//opencart

//System.out.println("No. of Elements present: "+nav);


		
	}

}
