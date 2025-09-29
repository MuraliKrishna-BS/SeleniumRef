package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;

public class DropDown_Hidden {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver= new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		
		Driver.get("https://opensource-demo.orangehrmlive.com/web/index.php");
		
		Driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		Driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		Driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		Driver.findElement(By.xpath("//a[@href='/web/index.php/pim/viewPimModule']//span")).click();
		//Thread.sleep(Duration.ofSeconds(5));
		Driver.findElement(By.xpath("//body[1]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[2]/form[1]/div[1]/div[1]/div[6]/div[1]/div[2]/div[1]/div[1]/div[1]")).click();
		//Driver.findElement(By.xpath("//span[normalize-space()='Automaton Tester']")).click();
		List<WebElement> JobTitles=Driver.findElements(By.xpath("//div[@role='listbox']/child::div/span"));
		
		for(WebElement JT:JobTitles) {
			System.out.println("JobTitles are: "+JT.getText());
		}
		
		

	}

}
