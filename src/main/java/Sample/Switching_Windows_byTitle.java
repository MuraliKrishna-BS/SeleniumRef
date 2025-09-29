package Sample;

import static org.openqa.selenium.By.xpath;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class Switching_Windows_byTitle {

	public static void main(String[] args) {

		ChromeOptions op = new ChromeOptions();
		op.addArguments("--Start-Maximized");
		op.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
		ChromeDriver Driver = new ChromeDriver(op);
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		Driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		String Parent = Driver.getWindowHandle();
		
		Driver.findElement(xpath("//div[@class=\"orangehrm-login-footer-sm\"]/a[@href='https://www.linkedin.com/company/orangehrm/mycompany/']")).click();
		Driver.findElement(xpath("//div[@class=\"orangehrm-login-footer-sm\"]/a[@href='https://www.facebook.com/OrangeHRM/']")).click();
		Driver.findElement(xpath("//div[@class=\"orangehrm-login-footer-sm\"]/a[@href='https://twitter.com/orangehrm?lang=en']")).click();
		Driver.findElement(xpath("//div[@class=\"orangehrm-login-footer-sm\"]/a[@href='https://www.youtube.com/c/OrangeHRMInc']")).click();
		
		Set<String> Windows=Driver.getWindowHandles();
		
		Map<String,String> M = new HashMap<>();
		
		for (String wid:Windows) {
			
			System.out.println(Driver.switchTo().window(wid).getTitle());
			M.put(Driver.switchTo().window(wid).getTitle(),wid);
		}
		
		WebDriver x=Driver.switchTo().window(Parent);
		System.out.println("Switching back to Parent \n Title of Page is: "+x.getTitle());
		
		System.out.println("HashMap details are:"+M);
		
		Driver.switchTo().window(M.get("X"));
		
	}

}
