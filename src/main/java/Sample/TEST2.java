package Sample;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TEST2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver Driver= new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://ui.vision/demo/webtest/frames");
		Thread.sleep(Duration.ofSeconds(2));
		JavascriptExecutor Js = (JavascriptExecutor)Driver;
		Js.executeScript("document.body.style.zoom='10%'");
	}

}
