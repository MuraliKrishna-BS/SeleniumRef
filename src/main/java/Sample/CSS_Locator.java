package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.*;

public class CSS_Locator {

	public static void main(String[] args) {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().window().maximize();
		Driver.get("https://demo.nopcommerce.com/");
		
		//1st case tag#id   id=small-searchterms tag=input
		//Driver.findElement(By.cssSelector("input#small-searchterms")).sendKeys("Sumsung s9");
		//Driver.findElement(By.cssSelector("#small-searchterms")).sendKeys("Sumsung s9");//tag is optional
		//2nd Case tag.classname
		//Driver.findElement(By.cssSelector("input.search-box-text")).sendKeys("Sumsung s9");
		//3rd Case tag[attribute="Value"]
		//Driver.findElement(By.cssSelector("input[placeholder='Search store']")).sendKeys("Sumsung s9");
		//4th Case tag.class[attribute="Value"]
		Driver.findElement(By.cssSelector("input.search-box-text[placeholder='Search store']")).sendKeys("Sumsung s9");

				
		
	}

}
