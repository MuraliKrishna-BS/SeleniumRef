package Sample;

import org.openqa.selenium.By;
import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ShadowDOM_Element4 {

	public static void main(String[] args) {

		ChromeOptions Op = new ChromeOptions();
		Op.addArguments("--Start-Maximized");
		Op.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
		ChromeDriver Driver = new ChromeDriver(Op);
		
		Driver.get("https://testautomationcentral.com/demo/shadow_dom.html");
		
		SearchContext sr1=Driver.findElement(By.cssSelector("#shadow-host")).getShadowRoot();
		
		WebElement txt=sr1.findElement(By.cssSelector("p"));
		
		System.out.println(txt.getText());

	}

}
