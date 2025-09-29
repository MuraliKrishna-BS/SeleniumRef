package Sample;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class DropDown_AutoSuggest {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		
		Driver.get("https://www.google.com/");
		Driver.findElement(By.xpath("//textarea[@id='APjFqb']")).sendKeys("selenium");
		Thread.sleep(Duration.ofSeconds(2));
		Driver.findElement(By.xpath("(//b)[2]")).click();
		
		
	}
	
}
