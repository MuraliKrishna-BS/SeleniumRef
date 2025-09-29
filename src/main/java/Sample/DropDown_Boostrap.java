package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.*;

public class DropDown_Boostrap {

	public static void main(String[] args) {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://www.jquery-az.com/boots/demo.php?ex=63.0_2");
		
		//Open dropdown
		Driver.findElement(By.xpath("//button[@type='button' and contains(@class ,'multiselect')]")).click();
		// select sngle element
	//	Driver.findElement(By.xpath("//input[@value='Java']")).click();
		//Selecting all checkbox
		List<WebElement> Ckboxes=Driver.findElements(By.xpath("//label[@class='checkbox']"));
		
		System.out.println(Ckboxes.size());
		
	/*for(int i=7; i<Ckboxes.size(); i++) {
			  System.out.println(Ckboxes.get(i).getText());
			  Ckboxes.get(i).click();
		}*/
		
	/*for(WebElement opt:Ckboxes) {
			System.out.println(opt.getText());
			
			opt.click();
		}*/
		
	for(WebElement opt1:Ckboxes) {
		
			String Element = opt1.getText();
			System.out.println(opt1.getText());
			
			if (Element.equals("Java") || Element.equals("Python") || Element.equals("MySQL"))
			{
			opt1.click();
			}
			}
			
	}
	}


