package JavaScript_Executor;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import org.openqa.selenium.*;

public class JavaScript_Executor_Demo1 {

	public static void main(String[] args) throws InterruptedException {


		WebDriver Driver= new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://testautomationpractice.blogspot.com/");
		
		/*
			1. Passing Text to input box using JavaScript Executor
			2. Clicking on Element
			3. Scrolling the Scroll bar, this we can't do in Selenium
			4. Scroll the page till element visible
			5. Scroll to the initial Position
			6. Scroll to the End of the Page
			7. Browser Zoom in/ Zoom out
	*/	
		
		//Definition for JavaScript Executor
		JavascriptExecutor Js = (JavascriptExecutor)Driver;
		
		//1. Passing Text to inputbox using JavaScript Executor
		
		WebElement Name= Driver.findElement(By.xpath("//input[@id='name']"));
		Js.executeScript("arguments[0].setAttribute('value','Muralikrishna')", Name);
		
		//2. Clicking on Element
		
		WebElement Male= Driver.findElement(By.xpath("//input[@id='male']"));
		Js.executeScript("arguments[0].click()", Male);
		
		//3. Scrolling the Scrol bar, this we can't do in Selenium
		System.out.println("3. Before: "+Js.executeScript("return window.pageYOffset;"));
		Js.executeScript("window.scrollBy(0,550)", "");
		System.out.println("3. After: "+Js.executeScript("return window.pageYOffset;"));
		Thread.sleep(Duration.ofSeconds(3));
		
		//4. Scroll the page till element visable
		System.out.println("\n4. Before: "+Js.executeScript("return window.pageYOffset;"));
		WebElement WTElement= Driver.findElement(By.xpath("//h2[normalize-space()='Web Table']"));
		Js.executeScript("arguments[0].scrollIntoView();", WTElement);
		System.out.println("4. After: "+Js.executeScript("return window.pageYOffset;"));
		Thread.sleep(Duration.ofSeconds(3));
		
		//5. Scroll to the initial Position
		System.out.println("\n5. Before: "+Js.executeScript("return window.pageYOffset;"));
		Js.executeScript("window.scrollBy(0, -document.body.scrollHeight)");
		System.out.println("5. After: "+Js.executeScript("return window.pageYOffset;"));
		Thread.sleep(Duration.ofSeconds(3));
		
		//6. Scroll to the End of the Page
		System.out.println("\n6. Before: "+Js.executeScript("return window.pageYOffset;"));
		Js.executeScript("window.scrollBy(0, document.body.scrollHeight)");
		System.out.println("6. After: "+Js.executeScript("return window.pageYOffset;"));
		Thread.sleep(Duration.ofSeconds(3));
		
		//7. Browser Zoom in/ Zomm out
		
		Js.executeScript("document.body.style.zoom='10%'");
		Thread.sleep(Duration.ofSeconds(3));
		Js.executeScript("document.body.style.zoom='100%'");
		

	}

}
