package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;

public class DropDown_A1 {

	public static void main(String[] args) {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		
		Driver.get(" https://phppot.com/demo/jquery-dependent-dropdown-list-countries-and-states/");
		Driver.findElement(By.xpath("//select[@onchange='getState(this.value);']")).click();
		List<WebElement> Country= Driver.findElements(By.xpath("//select[@onchange='getState(this.value);']/child::option"));
		//a) count total number of options
		System.out.println("Elements count:  "+Country.size());
		//b) print all the options 
		for(WebElement C:Country) {
		System.out.println(C.getText());
		}
		//c) select one option
		Driver.findElement(By.xpath("//option[@value='2']")).click();
		
	}

}
