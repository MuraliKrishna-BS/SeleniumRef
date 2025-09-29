package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

import org.openqa.selenium.*;

public class Action_MouseMove {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://demo.opencart.com/index.php?route=product/category&language=en-gb&path=20_27");
		
		Thread.sleep(Duration.ofSeconds(3));
	//Driver.findElement(By.xpath("//i[@class='fas fa-home']"));
		WebElement Desktop=Driver.findElement(By.xpath("//a[normalize-space()='Desktops']"));
		WebElement Mac=Driver.findElement(By.xpath("//a[normalize-space()='Mac (1)']"));
		
		Actions Act= new Actions(Driver);
		
		//Act.moveToElement(Desktop).moveToElement(Mac).click().perform();
		
		Action A1=Act.moveToElement(Desktop).moveToElement(Mac).click().build();
		A1.perform();
		
		//Thread.sleep(Duration.ofSeconds(2));
		
		
		
		
		

	}

}
