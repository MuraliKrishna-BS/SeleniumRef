package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

import org.openqa.selenium.*;

public class Action_RightClick {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver= new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("http://www.dhtmlgoodies.com/scripts/context-menu/context-menu.html");
		
		Actions Act = new Actions(Driver);
		
		WebElement Right=Driver.findElement(By.xpath("//html"));
		WebElement Home=Driver.findElement(By.xpath("//div[normalize-space()='Home']"));
		
		Act.contextClick(Right).perform();
		Thread.sleep(Duration.ofSeconds(5));
		Home.click();

	}

}
