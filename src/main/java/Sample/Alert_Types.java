package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import org.openqa.selenium.*;

public class Alert_Types {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().window().maximize();
		 Driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		 
	/*	//1. Normal Alert with OK Button
		 Driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		 Thread.sleep(Duration.ofSeconds(3));
		// Driver.switchTo().alert().accept();
		 Alert A1=Driver.switchTo().alert();
		 A1.accept();*/
		 
		 //2.  Confirmation Alert with OK & Cancel
	/*	 Driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		 Thread.sleep(Duration.ofSeconds(3));
		 
		// Driver.switchTo().alert().accept();
		 Driver.switchTo().alert().dismiss();*/
		 
		 //3. Prompt Alert with input box
		 Driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		 Alert A2=Driver.switchTo().alert();
		 System.out.println("Message on Alert:  "+A2.getText());
		 A2.sendKeys("Test Messgae from Script");
		 Thread.sleep(Duration.ofSeconds(3));
		 A2.accept();
		// A2.dismiss();
		 
		//p[@id='result']
		 
		String Text=Driver.findElement(By.xpath("//p[@id='result']")).getText();
		System.out.println(Text);
		
		
		 
	}

}
