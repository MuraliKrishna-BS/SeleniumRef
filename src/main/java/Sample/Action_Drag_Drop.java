package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

import org.openqa.selenium.*;

public class Action_Drag_Drop {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("http://www.dhtmlgoodies.com/scripts/drag-drop-custom/demo-drag-drop-3.html");
		
		WebElement S_Rome= Driver.findElement(By.xpath("//div[@id='box6']"));
		WebElement T_Italy= Driver.findElement(By.xpath("//div[@id='box106']"));
		WebElement S_Containor=Driver.findElement(By.xpath("//div[@id='capitals']"));
		
		Actions Act= new Actions(Driver);
		
		for (int i=0; i<=5; i++) {
		Act.dragAndDrop(S_Rome, T_Italy).perform();
		Thread.sleep(Duration.ofSeconds(2));
		Act.dragAndDrop(T_Italy, S_Containor).perform();
		Thread.sleep(Duration.ofSeconds(2));
		}
		
		

	}

}
