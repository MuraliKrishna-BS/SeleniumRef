package Sample;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SVG_Elements2 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//Login
		Driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
		Driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("admin123");
		Driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		//Driver.findElement(By.xpath("//a[@href='/web/index.php/recruitment/viewRecruitmentModule']//*[name()='svg']")).click();
		
		Actions act= new Actions(Driver);
		WebElement admin=Driver.findElement(By.xpath("//*[name()='path' and contains(@d,'M 480.469 ')]"));		
		//s1.click(); will not work for SVG elements
		
		act.click(admin).build().perform();
		
		Thread.sleep(Duration.ofSeconds(2));
		
		WebElement pim=Driver.findElement(By.xpath("//*[name()='path' and contains(@d,'M437,268.1')]"));		
		//pim.click(); //will not work for SVG elements
		
		act.click(pim).build().perform();
		Thread.sleep(Duration.ofSeconds(2));
		WebElement Leave=Driver.findElement(By.xpath("//*[name()='path' and contains(@d,'M 499.997 ')]"));		
		//Leave.click(); //will not work for SVG elements
		
		act.click(Leave).build().perform();
	}

}
