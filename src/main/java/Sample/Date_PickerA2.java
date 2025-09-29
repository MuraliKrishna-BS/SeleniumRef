package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;

public class Date_PickerA2 {
	
	static void DateSelector(WebDriver Driver, String Date, String Month, String Year) {
		WebElement Yr=Driver.findElement(By.xpath("//select[@aria-label='Select year']"));
		Select Y1 = new Select(Yr);
		Y1.selectByVisibleText(Year);
		Driver.findElement(By.xpath("//select[@aria-label='Select month']")).sendKeys(Month);
		Driver.findElement(By.xpath("//a[@data-date="+Date+"]")).click();
	}
	public static void main(String[] args) throws InterruptedException {
	
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://www.dummyticket.com/dummy-ticket-for-visa-application/");
		Thread.sleep(Duration.ofSeconds(3));
		
		Driver.findElement(By.xpath("//input[@value='3186']")).click();
		Driver.findElement(By.xpath("//input[@name='travname']")).sendKeys("Muralikrishna");
		Driver.findElement(By.xpath("//input[@name='travlastname']")).sendKeys("VS");
		Driver.findElement(By.xpath("//textarea[@name='order_comments']")).sendKeys("Delivery Note");
		Driver.findElement(By.xpath("//input[@name='dob']")).click();
		DateSelector( Driver, "25", "Oct", "1987");
		Driver.findElement(By.xpath("//span/input[@id='sex_1']")).click();
		Driver.findElement(By.xpath("//input[@id='traveltype_2'][@value='2']")).click();
		Driver.findElement(By.xpath("//input[@id='fromcity']")).sendKeys("Bangalore");
		Driver.findElement(By.xpath("//input[@id='tocity']")).sendKeys("Delhi");
		Driver.findElement(By.xpath("//div[@class='woocommerce-billing-fields']/p/child::span/input[@name='departon']")).click();
		DateSelector( Driver, "5", "Jan", "2025");
		Driver.findElement(By.xpath("//div[@class='woocommerce-billing-fields']/p/child::span/input[@name='returndate']")).click();
		DateSelector( Driver, "18", "Feb", "2025");
		
		Driver.findElement(By.xpath("//textarea[@id='notes']")).sendKeys("Automation Additional Information");
		Driver.findElement(By.xpath("//p[@id='reasondummy_field']//span[@role='presentation']")).click();
		List <WebElement> Pp =Driver.findElements(By.xpath("//span[@class='select2-results']/child::ul/li"));
		for(WebElement PP1:Pp) {
			
			if(PP1.getText().equals("Visa extension")) {
				PP1.click();
				break;
						}
		}
		
		Driver.findElement(By.xpath("//input[@value='3']")).click();
		Driver.findElement(By.xpath("//input[@name='billname']")).sendKeys("My Test Company");
		Driver.findElement(By.xpath("//input[@name='billing_phone']")).sendKeys("+1234567890");
		Driver.findElement(By.xpath("//input[@name='billing_email']")).sendKeys("ABCDEFGH@ABCD.CC.II");
		Driver.findElement(By.xpath("//input[@id='billing_address_1']")).sendKeys("Streat Address1");
		Driver.findElement(By.xpath("//input[@id='billing_address_2']")).sendKeys("Streat Address2");
		Driver.findElement(By.xpath("//input[@id='billing_city']")).sendKeys("Bangalore");
		Driver.findElement(By.xpath("//span[@aria-label='State / District / Province']//span[@role='presentation']")).click();
			
		List <WebElement> ST1 =Driver.findElements(By.xpath("//body/span/span[@dir='ltr']/span[2]/child::ul/li"));
		for(WebElement SST2:ST1) {
			
			if(SST2.getText().equals("Karnataka")) {
				SST2.click();
				break;
						}
		}
		
		Driver.findElement(By.xpath("//input[@id='billing_postcode']")).sendKeys("560014");
		Thread.sleep(Duration.ofSeconds(2));
		Driver.findElement(By.xpath("//button[@class='button alt']")).click();
	}

}
