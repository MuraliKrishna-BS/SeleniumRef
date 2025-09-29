package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import org.openqa.selenium.*;

public class Frame_2 {

	public static void main(String[] args) {
		
		WebDriver Driver= new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Driver.manage().window().maximize();
		
		Driver.get("https://ui.vision/demo/webtest/frames/");
		WebElement	F5=Driver.findElement(By.xpath("//frame[@src='frame_5.html']"));
		Driver.switchTo().frame(F5);
		Driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Frame5 Text");
		Driver.findElement(By.xpath("//a[@href='https://a9t9.com']")).click();
		
		 WebElement img1=Driver.findElement(By.xpath("//img[@alt='UI Vision by a9t9 software - Image-Driven Automation']"));
		 System.out.println("Display status of Logo: "+img1.isDisplayed());
		 Driver.switchTo().defaultContent();
		 Driver.close();
		
	}

}
