package Sample;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class ToolTips {

	public static void main(String[] args) {

		ChromeOptions op = new ChromeOptions();
		op.addArguments("--Start-Maximized");
		op.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
		ChromeDriver Driver = new ChromeDriver(op);
		Actions act = new Actions(Driver);
		Driver.get("https://demoqa.com/login");
		
		WebElement loginbutton=Driver.findElement(By.cssSelector("#login"));
		act.scrollByAmount(0, 500).build().perform();
		loginbutton.click();
		
		WebElement Uname= Driver.findElement(By.cssSelector("#userName"));
		
		
		String Msg=	Uname.getDomProperty("validationMessage");
		System.out.println("Tool Tip Message :"+Msg);

	}

}
