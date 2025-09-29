package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import org.openqa.selenium.*;

public class Frame_Types {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver=new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		Driver.manage().window().maximize();
		
		Driver.get("https://ui.vision/demo/webtest/frames/");
		
		//Frame1
		WebElement F1=Driver.findElement(By.xpath("//frame[@src='frame_1.html']"));
		Driver.switchTo().frame(F1);
		Driver.findElement(By.xpath("(//input[@type='text'])")).sendKeys("Frame1 Text");
		Driver.switchTo().defaultContent(); //should required to go out the frame to identify the elements out of the frame
		
		//Frame2
		WebElement F2=Driver.findElement(By.xpath("//frame[@src='frame_2.html']"));
		Driver.switchTo().frame(F2);
		Driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Frame2 Text");
		Driver.switchTo().defaultContent();
		
		//Frame3 (Contains Internal Frames or Nexted Frames
		WebElement F3=Driver.findElement(By.xpath("//frame[@src='frame_3.html']"));
		Driver.switchTo().frame(F3);
		Driver.findElement(By.xpath("//input[@type='text']")).sendKeys("Frame3 Text");
		// Switching to the inner frames
		Driver.switchTo().frame(0); // index is zero- because we have only one internal frame
		Driver.findElement(By.xpath("//div[@class='Od2TWd hYsg7c']//div[@class='AB7Lab Id5V1']")).click();
		Driver.switchTo().defaultContent();
		
		Thread.sleep(Duration.ofSeconds(3));
		
		Driver.close();
		
		
		
		
		
		
		
		

	}

}
