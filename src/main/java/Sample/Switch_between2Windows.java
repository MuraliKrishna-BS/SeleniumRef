package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.lang.reflect.Array;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.*;

public class Switch_between2Windows {

	public static void main(String[] args) {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//Driver.manage().window().maximize();
		Driver.get("https://demo.nopcommerce.com/");
		
		//Driver.switchTo().newWindow(WindowType.WINDOW);
		Driver.switchTo().newWindow(WindowType.TAB);
		Driver.get("https://www.opencart.com");

		Set<String>WIDs=Driver.getWindowHandles();
		List<String> Ses= new ArrayList<String>(WIDs);	
		
	}

}
