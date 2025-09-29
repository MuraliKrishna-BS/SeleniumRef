package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.function.Function;

import org.openqa.selenium.*;

public class WaitingMethods1 {

	public static void main(String[] args) throws InterruptedException {
		
		
			WebDriver Driver= new ChromeDriver();
			Driver.manage().window().maximize();
			Driver.get("https://opensource-demo.orangehrmlive.com/");
		
			
		//1.Thread.sleep(1000);
	/*	Thread.sleep(Duration.ofSeconds(3));
		Driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Muralikrishna");*/
		
		//2.implicit wait [element load]
	/*Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
		Driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Muralikrishna");	*/
			
		//2.1 for Page load [this was not working]
	/*	Driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
			Driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Muralikrishna");	*/
			
			
		//3.Explicit wait
	/*	WebDriverWait Wait1= new WebDriverWait(Driver,Duration.ofSeconds(2));	
		Wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Username']")));	
		Driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Muralikrishna");*/
		
		//4.Fluent wait
	/*		Wait<WebDriver> Wait1= new FluentWait<WebDriver>(Driver)
					.withTimeout(Duration.ofSeconds(5))
					.pollingEvery(Duration.ofSeconds(1))
					.ignoring(NoSuchElementException.class);
			
			  WebElement foo = Wait1.until(new Function<WebDriver, WebElement>() {
				     public WebElement apply(WebDriver driver) {
				       return driver.findElement(By.xpath("//input[@placeholder='Username']"));
				     }
				   });

			foo.sendKeys("Muralikrishna");*/
			
		
				
	
				
				
				}
			}
		
		

		


	
		
		

		

	

	


 