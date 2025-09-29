package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

import org.openqa.selenium.*;

public class Action_DoubleClick {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Driver.manage().window().maximize();
		Driver.get("https://testautomationpractice.blogspot.com/");
		
		Actions Act = new Actions(Driver);
		
		String InputValue= "Murali";
		
		//Driver.findElement(By.xpath("//input[@id='field2']"));
		Driver.findElement(By.xpath("//input[@id='field1']")).clear();
		Driver.findElement(By.xpath("//input[@id='field1']")).sendKeys(InputValue);
		
		WebElement Button=Driver.findElement(By.xpath("//button[normalize-space()='Copy Text']"));
		
		Act.doubleClick(Button).perform();
		WebElement Text2=Driver.findElement(By.xpath("//input[@id='field2']"));
		
		String OutputValue  =Text2.getAttribute("value");
		
		System.out.println(OutputValue);
		
		if(InputValue.equals(OutputValue)) {
			
			System.out.println("Pass");
		}
		else
			System.out.println("Fail");
		
	}

}
