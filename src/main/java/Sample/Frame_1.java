package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import org.openqa.selenium.*;

public class Frame_1 {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://mypage.rediff.com/login/dologin");
		//Thread.sleep(3);
		Driver.findElement(By.xpath("//input[@type='submit']")).click();
		Thread.sleep(15);
		Driver.switchTo().alert().accept();
		
		
		

	}

}
