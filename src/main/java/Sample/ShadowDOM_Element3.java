package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

import org.openqa.selenium.*;

public class ShadowDOM_Element3 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("http://www.uitestingplayground.com/shadowdom");
		
		SearchContext shadow=	Driver.findElement(By.cssSelector("guid-generator")).getShadowRoot();
		Thread.sleep(Duration.ofSeconds(1));
		shadow.findElement(By.cssSelector("#buttonGenerate")).click();
		shadow.findElement(By.cssSelector("#buttonCopy")).click();
		String text=shadow.findElement(By.cssSelector("#editField")).getAttribute("value");
		System.out.println("Generated text is: "+text);
	}

}
