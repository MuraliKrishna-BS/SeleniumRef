package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;

public class DropDown_Select {

	public static void main(String[] args) {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://testautomationpractice.blogspot.com");
		
		//Driver.findElement(By.xpath("//select[@id='country']")).sendKeys("France");
		WebElement Dropdown1=Driver.findElement(By.xpath("//select[@id='country']"));
		Select DD1 = new Select(Dropdown1);
		DD1.selectByVisibleText("United Kingdom");
		//DD1.selectByValue("uk");
		
		List<WebElement> DD_Elements = Driver.findElements(By.xpath("//select[@id='country']/child::*"));
		System.out.println("Total Elements available in Country Dropdown: \n"+DD_Elements.size());
		
	/*	for(int i=0;i<DD_Elements.size();i++) {
			System.out.println(DD_Elements.get(i).getText());   
		}*/
		
		for(WebElement Opt:DD_Elements ) {
			
			System.out.println(Opt.getText());
		}

	}

}
