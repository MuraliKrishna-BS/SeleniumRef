package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.*;

public class SwitchingWindows1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().window().maximize();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		Driver.get("https://testautomationpractice.blogspot.com/");
		//Thread.sleep(Duration.ofSeconds(5));on enalbe elements will not identifies
		Driver.findElement(By.xpath("//input[@id='Wikipedia1_wikipedia-search-input']")).sendKeys("seleniam");
		Driver.findElement(By.xpath("//input[@type='submit']")).click();
		
int Size=Driver.findElements(By.xpath("//div[@id='Wikipedia1_wikipedia-search-results-header']/following-sibling::div[1]/child::*/child::a")).size();
       List<WebElement>  Elements = Driver.findElements(By.xpath("//div[@id='Wikipedia1_wikipedia-search-results-header']/following-sibling::div[1]/child::*/child::a"));
System.out.println(Size);

/*for (int i=0; i<Size; i++) {
	
	System.out.println(Elements.get(i).getText());
	Thread.sleep(Duration.ofSeconds(1));
	Elements.get(i).click();
	
}	*/

//advanced for loop

for( WebElement	i:Elements) {
	Thread.sleep(Duration.ofSeconds(1));
	i.click();
}

int Count = 0;
for (int j=0; j<Size; j++) {
	
//	System.out.println(Elements.get(i).getText());
	//Elements.get(i).click();
	
	String MyEle=Elements.get(j).getText();
	
	
	if (MyEle.contentEquals("Selenium (software)") ) {
		
		System.out.println(Elements.get(j).getText());
		Count = j;
		System.out.println("Found the Text: \n Selenium in biology"+Count);
		
	}
	}

System.out.println("My Count is:"+Count);



Set<String>	WindowID=Driver.getWindowHandles();
List<String> Winlist = new ArrayList<String>(WindowID);


	Driver.switchTo().window(Winlist.get(1));
	//Driver.switchTo().window(Winlist.get(Count+1)).close();

//0.homepage 1.Selenium (software)



//	Driver.close();
	}

}
