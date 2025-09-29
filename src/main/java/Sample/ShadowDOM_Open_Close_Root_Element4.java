package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

import org.openqa.selenium.*;

public class ShadowDOM_Open_Close_Root_Element4 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://letcode.in/shadow");
		
		SearchContext shadow1=	Driver.findElement(By.cssSelector("#open-shadow")).getShadowRoot();
		Thread.sleep(Duration.ofSeconds(1));
		shadow1.findElement(By.cssSelector("#fname")).sendKeys("Muralikrishna");
		Thread.sleep(Duration.ofSeconds(1));
		Actions act = new Actions(Driver);
		SearchContext shadow2=	Driver.findElement(By.cssSelector("my-web-component")).getShadowRoot();
		Thread.sleep(Duration.ofSeconds(1));
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).sendKeys("BS").build().perform();
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).sendKeys("murali@xyz.ooo").build().perform();
		
	//	shadow2.findElement(By.cssSelector("#lname")).sendKeys("BS");
		//Driver.findElement(By.cssSelector("#lname")).sendKeys("BS");
		
		
	}

}
