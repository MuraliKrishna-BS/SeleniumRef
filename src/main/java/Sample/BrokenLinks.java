package Sample;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 * Link should contain href value
 * Verfify the server response status code 
 * Status code for Broken >=400 
 * Status code for not a broken <400
 */

public class BrokenLinks {

	public static void main(String[] args) throws IOException {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		Driver.manage().window().maximize();
		Driver.get("http://www.deadlinkcity.com/");
		int BrokenLinkscount=0;
		List<WebElement> links=Driver.findElements(By.tagName("a"));
		System.out.println("Total No of Links "+ links.size());
		
		//Verify href values in links
		
		for(WebElement WebLinks:links) {
			
			String hrefvalue=WebLinks.getAttribute("href");
			
			if(hrefvalue==null || hrefvalue.isBlank()) {
				System.out.println("Href link: "+hrefvalue+ "==>No href. value to check");
				continue;
			}
			URL urllink = new URL(hrefvalue);
			HttpURLConnection conn=(HttpURLConnection) urllink.openConnection();
			if(conn.getResponseCode() >=400) {
				System.out.println(hrefvalue+"===> Broken Link");
				BrokenLinkscount++;
			}
			else {
				System.out.println(hrefvalue+"===> Proper Link");
			//	WebLinks.click().
				
			}
			
			
		}
		System.out.println("No. of Broke Links : "+BrokenLinkscount);
	}

}
