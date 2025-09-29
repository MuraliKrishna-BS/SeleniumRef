package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.*;

public class Screen_Shots {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://testautomationpractice.blogspot.com/");
		
		//1. Full Screen shot
		TakesScreenshot SS=(TakesScreenshot)Driver;
		File MySS1 = new File("C:\\Users\\Muralikrishna\\eclipse-workspace\\SeleniumAID\\ScreenShots\\SS1.png");
		SS.getScreenshotAs(OutputType.FILE).renameTo(MySS1);
		
		//2. Grop of WebElement Screen shot
		
		 WebElement Days=Driver.findElement(By.xpath("//div[@id='post-body-1307673142697428135']/child::div[4]"));
		 JavascriptExecutor Js = (JavascriptExecutor)Driver;
		 Js.executeScript("arguments[0].scrollIntoView();", Days);
		 Thread.sleep(Duration.ofSeconds(2));
		 File MySS2 = new File("C:\\Users\\Muralikrishna\\eclipse-workspace\\SeleniumAID\\ScreenShots\\SS2.png");
		 Days.getScreenshotAs(OutputType.FILE).renameTo(MySS2);

		 
		 TakesScreenshot SS1=(TakesScreenshot)Driver;
			File MySS3 = new File("C:\\Users\\Muralikrishna\\eclipse-workspace\\SeleniumAID\\ScreenShots\\SS3.png");
			SS1.getScreenshotAs(OutputType.FILE).renameTo(MySS3);
			
		//3.  WebElement Screen shot
			
			WebElement TextBox=Driver.findElement(By.xpath("//input[@id='field1']"));
			// JavascriptExecutor Js = (JavascriptExecutor)Driver;
			 Js.executeScript("arguments[0].scrollIntoView();", TextBox);
			 Thread.sleep(Duration.ofSeconds(2));
			 File MySS4 = new File("C:\\Users\\Muralikrishna\\eclipse-workspace\\SeleniumAID\\ScreenShots\\SS4.png");
			 Days.getScreenshotAs(OutputType.FILE).renameTo(MySS4);	
	}

}
