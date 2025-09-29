package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.lang.reflect.Array;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.*;

public class Switch_Window_TabScreens {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://demo.nopcommerce.com/");
		
		WebElement Reg= Driver.findElement(By.xpath("//a[@class='ico-register']"));
		
		Actions Act = new Actions(Driver);
		Act.keyDown(Keys.CONTROL).click(Reg).keyUp(Keys.CONTROL).perform();
		
		Set <String> Wids=Driver.getWindowHandles();
		List<String> Sess= new ArrayList <String>(Wids);
		
		Driver.switchTo().window(Sess.get(1));
		
		Driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys("GaganDeep");
		
		Thread.sleep(Duration.ofSeconds(2));
		
		Driver.switchTo().window(Sess.get(0));
		
		
		
		

	}

}
