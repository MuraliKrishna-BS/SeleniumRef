package Sample;

import java.time.Duration;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeOptions;

public class SSL_Acces {

	public static void main(String[] args) {
		
		ChromeOptions ChOp= new ChromeOptions();
		ChOp.setAcceptInsecureCerts(true);// without this statement giving error
		
		WebDriver Driver= new ChromeDriver(ChOp);
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://expired.badssl.com");
		System.out.println(Driver.getTitle());
		

	}

}
