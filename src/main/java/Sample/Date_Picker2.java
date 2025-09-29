package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;

public class Date_Picker2 {

	public static void main(String[] args) {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://testautomationpractice.blogspot.com/");
		
		Driver.switchTo().frame("frame-one796456169");
		
		Driver.findElement(By.xpath("//span[@class='icon_calendar']")).click();
	//Month Selection	
		String GMonth= "July";
		for(int i=0; i<=11;i++) {
			
			String CMonth=Driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();	
		if(CMonth.equals(GMonth)) {
			break;
				}
		else
		Driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();
		
		}
		
		// Year Selection
		String Year="1983";
				Driver.findElement(By.xpath("//select[@class='ui-datepicker-year']/option[@value="+Year+"]")).click();
		
		//Date Selection
		String Date="2";
		List<WebElement> SDate=Driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']/tbody/tr/td/a"));
		
		for(WebElement SD:SDate ) {
			
			if (SD.getText().equals(Date)) {
				SD.click();
				break;
			}
		}
	
		
	
		
	
		
		
		//Driver.close();
		

	}

}
