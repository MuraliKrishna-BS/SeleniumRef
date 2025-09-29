package Sample;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SVG_Elements1 {

	public static void main(String[] args) {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//Login
		Driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		Driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		Driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		Driver.findElement(By.xpath("//a[@href='/web/index.php/recruitment/viewRecruitmentModule']//*[name()='svg']")).click();
		
		
		

	}

}
