package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import java.time.Duration;

import org.openqa.selenium.*;

public class Action_Slide {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().window().maximize();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.get("http://www.dhtmlgoodies.com/packages/dhtml-suite-for-applications/demos/demo-slider-1.html");

		WebElement SH1=Driver.findElement(By.xpath("//img[@id='sliderForObject0']"));
		WebElement SH2=Driver.findElement(By.xpath("//img[@id='sliderForObject1']"));
		WebElement SH3=Driver.findElement(By.xpath("//img[@id='sliderForObject2']"));
		
		Point P1=SH1.getLocation();
		System.out.println("S1 Location : "+P1);
		System.out.println("S2 Location : "+SH2.getLocation());
		System.out.println("S3 Location : "+SH3.getLocation());
		
		
		Actions Act = new Actions(Driver);
		Thread.sleep(Duration.ofSeconds(2));
		Act.dragAndDropBy(SH1, -120, 197).perform();
		Thread.sleep(Duration.ofSeconds(2));
		Act.dragAndDropBy(SH2, 20, 218).perform();
		Thread.sleep(Duration.ofSeconds(2));
		Act.dragAndDropBy(SH3, 120, 239).perform();
		
		WebElement SV1=Driver.findElement(By.xpath("//img[@id='sliderForObject3']"));
		WebElement SV2=Driver.findElement(By.xpath("//img[@id='sliderForObject4']"));
		WebElement SV3=Driver.findElement(By.xpath("//img[@id='sliderForObject5']"));
		
		System.out.println("SV1 Location : "+SV1.getLocation());
		System.out.println("SV2 Location : "+SV2.getLocation());
		System.out.println("SV3 Location : "+SV3.getLocation());
		
		Thread.sleep(Duration.ofSeconds(2));
		Act.dragAndDropBy(SV1, 383, -50).perform();
		Thread.sleep(Duration.ofSeconds(2));
		Act.dragAndDropBy(SV2, 413, -75).perform();
		Thread.sleep(Duration.ofSeconds(2));
		Act.dragAndDropBy(SV3, 443, -50).perform();
		
		
		
	}

}
