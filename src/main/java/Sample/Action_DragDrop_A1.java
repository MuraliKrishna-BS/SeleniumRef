package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

import org.openqa.selenium.*;

public class Action_DragDrop_A1 {

	public static void main(String[] args) {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://testautomationpractice.blogspot.com/");
		
		WebElement Source=Driver.findElement(By.xpath("//p[normalize-space()='Drag me to my target']"));
		WebElement Target=Driver.findElement(By.xpath("//div[@id='droppable']"));
		String Before=Driver.findElement(By.xpath("//div[@id='droppable']//p")).getText();
		
		Actions Act= new Actions(Driver);
		
		Action A=Act.dragAndDrop(Source, Target).build();
		
		A.perform();
		
		String After=Driver.findElement(By.xpath("//div[@id='droppable']//p")).getText();
		
		System.out.println("Before Value =" + Before);
		System.out.println("After Value =" +After);
		
		

	}

}
