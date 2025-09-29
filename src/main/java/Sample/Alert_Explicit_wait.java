package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import org.openqa.selenium.*;

public class Alert_Explicit_wait {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().window().maximize();
		
		WebDriverWait ExWait= new WebDriverWait(Driver,Duration.ofSeconds(10)); //Explicit Wait Declaration

		Driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		Driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		
		Thread.sleep(Duration.ofSeconds(3));
		
		Alert	Alert1=ExWait.until(ExpectedConditions.alertIsPresent()); //Waiting till Alert appeare
		Alert1.accept();
		
	}

}
