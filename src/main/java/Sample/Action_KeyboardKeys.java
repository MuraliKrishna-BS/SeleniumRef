package Sample;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Action_KeyboardKeys {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver Driver = new ChromeDriver();
		Driver.manage().window().maximize();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.get("https://text-compare.com/");
		
		WebElement Textbox = Driver.findElement(By.xpath("//textarea[@id='inputText1']"));
		
		Textbox.sendKeys("Automation");
		Actions Act = new Actions(Driver);
		
		//Control + A
		Act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
		
		// Control+ C
		Act.keyDown(Keys.CONTROL).sendKeys("X").keyUp(Keys.CONTROL).perform();
		
		// TAB
		Act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		
		// Contol+ V
		Act.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();
		
	}

}
