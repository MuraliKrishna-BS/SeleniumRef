package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.*;

public class WebDriver_Methods1 extends Dr {
		
	public static void main(String[] args) {
		
		MaximizeMethod();
		System.out.println("\nGet Methods Starts:\n");
		DriverGetMethods();
		System.out.println("\nConditinal Methods Starts:\n");
		ConditionalMethods();
		QuiteMethod();
		
		
	}
	
	private static void ConditionalMethods() {
///********************Driver Conditional Methods************/////////////
		// Always Returns Boolean values (True/False)
	/*	//1. isDisplayed() - we can check display status of the element
	 boolean Image = Driver.findElement(By.xpath("//img[@title='Gmail inbox screen with enlarged function icons arranged horizontally']")).isDisplayed();	
	  System.out.println("Display Status of Image: "+Image);
	  
	  //2. isEnabled() - we can check enable/disable status of the element/operational element
	  boolean button = Driver.findElement(By.xpath("//a[@data-label='header'][normalize-space()='For work']")).isEnabled();
	  System.out.println("Button Enable Status of Image: "+button);*/
	  
	  //3.isSelected() - we can use to check the element is selected or not
		boolean Checbox1 =  Driver.findElement(By.xpath("//input[@id='ckbSave']")).isSelected();
		System.out.println("Checkbox Status : "+Checbox1);
		Driver.findElement(By.xpath("//input[@id='ckbSave']")).click();
		boolean Checbox2 =  Driver.findElement(By.xpath("//input[@id='ckbSave']")).isSelected();
		System.out.println("Checkbox Status : "+Checbox2);
	}

	private static void DriverGetMethods() {
		///********************Driver Get Methods************/////////////
		//1. get(url) - opens the url on the browser
	//	Driver.get("https://www.google.com/intl/en-US/gmail/about");
		Driver.get("https://hrms.arms.aero/adrenalin/Login.aspx");
		//2. getTitle() - returns title of the page
		System.out.println("Title of the Page:  "+Driver.getTitle());
		
		//3.getCurrentUrl() - retuns URL of the page
		System.out.println("Current URL:  "+Driver.getCurrentUrl());
		
		//4. getPageSource()- returns source code of the page
	//	System.out.println("\n Page Source:  \nn"+Driver.getPageSource());
		
		//5. getWindowHandle() - returns ID of the single Browser window
		System.out.println("Web Page ID:  "+Driver.getWindowHandle());
		
	/*	//6. getWindowHandles() - retuns ID's of the multiple browser windows
		Driver.findElement(By.xpath("//img[@title='Google']")).click();
		System.out.println("Web Page IDs:  "+Driver.getWindowHandles());*/
		
	}
	private static void MaximizeMethod() {
		//WebDriver Driver= new ChromeDriver();
				Driver.manage().window().maximize();
		}
	private static void QuiteMethod() {
		Driver.quit();
		}
	
}

 class Dr {
	 
	  static WebDriver Driver = new ChromeDriver();
		
}


