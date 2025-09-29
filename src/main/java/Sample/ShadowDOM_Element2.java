package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

import org.openqa.selenium.*;

public class ShadowDOM_Element2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://testautomationpractice.blogspot.com/");
		Actions Act = new Actions(Driver);
		WebElement ss=Driver.findElement(By.xpath("//h2[normalize-space()='ShadowDOM']"));
		Act.moveToElement(ss).build().perform();
		Act.scrollByAmount(0, 500).build().perform();
		Driver.findElement(By.xpath("//div[@class='container']//div[1]//input[1]")).sendKeys("Test");
	//	Driver.findElement(By.cssSelector("input[id='input1']")).sendKeys("FROM CSS SELECTOR");
		Driver.findElement(By.cssSelector("#input1")).sendKeys("FROM CSS SELECTOR");
		
		
		//This Element is inside single shadow DOM.
		//String cssSelectorForHost1 = "book-app[apptitle='BOOKS']";
		//Thread.sleep(1000);
		SearchContext shadow = Driver.findElement(By.cssSelector("#shadow_host")).getShadowRoot();
		Thread.sleep(1000);
		shadow.findElement(By.cssSelector("input[type='checkbox']")).click();
		WebElement f1=shadow.findElement(By.cssSelector("a[href='https://www.pavantestingtools.com/']"));
		Thread.sleep(1000);
		shadow.findElement(By.cssSelector("input[type='text']")).sendKeys("My Test on ShadowDOM textbox");
		Thread.sleep(1000);
		//Driver.findElement(By.cssSelector("a[href='https://www.youtube.com/@sdetpavan/videos']")).click();
		//Thread.sleep(2000);
		//Driver.navigate().back();
		//Thread.sleep(2000);
	//	shadow.findElement(By.cssSelector("input[type='file']")).click();
		WebElement fiel=shadow.findElement(By.cssSelector("input[type='file']"));
		Act.click(f1).build().perform();
		
		//This Element is inside single shadow DOM.
		
		//SearchContext shadow1 = Driver.findElement(By.cssSelector("body > div:nth-child(4) > div:nth-child(2) > div:nth-child(2) > div:nth-child(2) > footer:nth-child(4) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2) > table:nth-child(2) > tbody:nth-child(1) > tr:nth-child(1) > td:nth-child(2) > div:nth-child(1) > div:nth-child(1) > div:nth-child(2) > div:nth-child(2)")).getShadowRoot();
		//Thread.sleep(1000);
		//shadow1.findElement(By.cssSelector("div > a[href='https://www.pavantestingtools.com/']")).click();
	}

}
