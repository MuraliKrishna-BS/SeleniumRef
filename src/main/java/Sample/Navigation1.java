package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import org.openqa.selenium.*;

public class Navigation1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().window().maximize();
		
		Driver.navigate().to("https://hrms.arms.aero/adrenalin/Login.aspx");
		Thread.sleep(Duration.ofSeconds(3));
		Driver.navigate().to("https://www.selenium.dev/documentation/");
		Thread.sleep(Duration.ofSeconds(3));
		Driver.navigate().back();
		Thread.sleep(Duration.ofSeconds(3));
		Driver.navigate().forward();
		Thread.sleep(Duration.ofSeconds(3));
		System.out.println("Now we will Refresh");
		Driver.navigate().refresh();
		
		
		
		

	}

}
