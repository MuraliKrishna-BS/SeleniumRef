package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.*;

public class SwitchingWindows {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver = new ChromeDriver();
		
		Driver.get("https://www.google.com/intl/en-US/gmail/about/");
		Driver.findElement(By.xpath("//img[@title='Google']")).click();
		
	Set<String>	WindowIDs= Driver.getWindowHandles();
	List<String> Winlist = new ArrayList<String>(WindowIDs);
	Thread.sleep(Duration.ofSeconds(3));
	Driver.switchTo().window(Winlist.get(0));
	Thread.sleep(Duration.ofSeconds(3));
	Driver.switchTo().window(Winlist.get(1));
		

	}

}
