package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;

public class Date_Picker1 {
	
	static void DateSelection(WebDriver Driver, String Date, String Month, String Year ) {
		
		//Using Logic to Pick Date
				Driver.findElement(By.xpath("//input[@id='datepicker']")).click();
				
				while(true) {
					String CurrentMonth= Driver.findElement(By.xpath("//span[@class='ui-datepicker-month']")).getText();
					String CurrentYear= Driver.findElement(By.xpath("//span[@class='ui-datepicker-year']")).getText();
					
					if(CurrentMonth.equals(Month) && CurrentYear.equals(Year) ) {
						break;
					}
								
					Driver.findElement(By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-w']")).click();	//Previous
					
				}
				
				
					List<WebElement> TDays=Driver.findElements(By.xpath("//tbody/tr/td/a[@class='ui-state-default']"));
					for(WebElement Day1:TDays) {
						
						if(Day1.getText().equals(Date)) {
							Day1.click();
							break;
						}
						
					}
		
		
	}

	public static void main(String[] args) {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://jqueryui.com/datepicker/");
		Driver.switchTo().frame(0);
		// Using SendKeys
	/*	Driver.findElement(By.xpath("//input[@id='datepicker']")).sendKeys("07/17/2023");
		Driver.findElement(By.xpath("//body//p")).click(); */
		
		DateSelection(Driver, "14","August","2023");
		
	/*	int Days=Driver.findElements(By.xpath("//tbody/tr/td/a[@class='ui-state-default']")).size();
		System.out.println("Size: "+Days);
		for(int i=0; i<=Days; i++) {
			
			if(TDays.get(i).getText().equals(Day))
			{
			
			TDays.get(i).click();
			break;
			}
		System.out.println(	TDays.get(i).getText());
			
		}*/
		
		
		
		
			
		
			
		
	//Driver.close();
		
		
		

	}

}
