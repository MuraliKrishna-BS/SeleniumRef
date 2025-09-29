package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;

public class DropDown_A3 {

	public static void main(String[] args) {
		
		WebDriver Driver= new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		
		Driver.get("https://testautomationpractice.blogspot.com/");
		
		//Driver.findElement(By.xpath("//option[@value='green']")).click();
		List<WebElement> Colors= Driver.findElements(By.xpath("//div[6]//select[1]/child::option"));
		
		for(WebElement Clr:Colors) {
			
			if (Clr.getText().equals("Green")  || Clr.getText().equals("White")) {
			Clr.click();
			}
		}
		
		

	}

}
