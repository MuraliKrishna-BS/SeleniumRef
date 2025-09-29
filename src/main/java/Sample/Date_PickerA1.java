package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import org.openqa.selenium.*;

public class Date_PickerA1 {
	
	static void DateSelector(WebDriver Driver, String Date, String Month, String Year) {
		
		
		while(true) {
			String CYear= Driver.findElement(By.xpath("//body/div/div/div/span[1]")).getText();
			if(Year.equals(CYear)) {
				break;
			}
			Driver.findElement(By.xpath("//a[@title='Next']//span")).click();
				}
		Driver.findElement(By.xpath("//select[@aria-label='Select month']")).sendKeys(Month);
		Driver.findElement(By.xpath("//a[@data-date="+Date+"]")).click();
		}

	public static void main(String[] args) throws InterruptedException {
		 
		WebDriver Driver= new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Driver.manage().window().maximize();
		Driver.get("https://dummy-tickets.com/buyticket");
		Driver.findElement(By.xpath("//a[@data-tab='#twotabtabtthree']")).click();
		Driver.findElement(By.xpath("(//input[@name='source[]'])[4]")).sendKeys("BLZ");
		Thread.sleep(Duration.ofSeconds(2));
		Driver.findElement(By.xpath("//li//div[1]//div[1]//div[3][text()='BLZ']")).click();
		
		Driver.findElement(By.xpath("(//input[@name='destination[]'])[4]")).sendKeys("ABD");
		Thread.sleep(Duration.ofSeconds(2));
		Driver.findElement(By.xpath("//li//div[1]//div[1]//div[3][text()='ABD']")).click();
		Driver.findElement(By.xpath("(//input[@placeholder='Departure Date'])[4]")).click();
		Driver.findElement(By.xpath("//select[@aria-label='Select month']")).sendKeys("Feb");
		Driver.findElement(By.xpath("//select[@aria-label='Select year']")).sendKeys("2025");
		Driver.findElement(By.xpath("//a[normalize-space()='20']")).click();
		Driver.findElement(By.xpath("(//input[@name='city[]'])[2]")).sendKeys("Abadan");
		Thread.sleep(Duration.ofSeconds(2));
		Driver.findElement(By.xpath("//input[@name='city[]']/following-sibling::ul/li//div/p")).click();
		
		
		//checkin
		Driver.findElement(By.xpath("(//input[@name='checkin[]'])[2]")).click();
		DateSelector( Driver, "19", "Mar", "2027");
		//checkout
		Driver.findElement(By.xpath("(//input[@name='checkout[]'])[2]")).click();
		DateSelector( Driver, "29", "Apr", "2028");
		System.out.println("Wait......");
		Thread.sleep(Duration.ofSeconds(5));
		//Submit
		Driver.findElement(By.xpath("(//input[@value='Submit'])[5]")).click();
		System.out.println("Submited......");
		
	}

}
