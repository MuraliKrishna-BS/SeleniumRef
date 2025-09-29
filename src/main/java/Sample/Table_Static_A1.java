package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Arrays;

import org.openqa.selenium.*;

public class Table_Static_A1 {

	public static void main(String[] args) {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		
		Driver.get("https://blazedemo.com/");
		Driver.findElement(By.xpath("//select[@name='fromPort']")).sendKeys("Maxico City");
		Driver.findElement(By.xpath("//select[@name='toPort']")).sendKeys("New York");
		Driver.findElement(By.xpath("//input[@value='Find Flights']")).click();
		
		int Rows= Driver.findElements(By.xpath("//table[@class='table']//tbody//tr")).size();
		System.out.println("Total Rows: "+Rows);
		int Cols=Driver.findElements(By.xpath("//table[@class='table']//tr[1]/th")).size();
		System.out.println("Total Columns: "+Cols);
		
		String PriceArry[]= new String[Rows];
		
		for(int R=1; R<=Rows; R++) {
			
			String Price=Driver.findElement(By.xpath("//table[@class='table']//tr["+R+"]/td[6]")).getText();
			
			PriceArry[R-1]=Price;
		}
		
		
		
		 System.out.println(Arrays.toString(PriceArry));
	   Arrays.sort(PriceArry);
	    
	  System.out.println(Arrays.toString(PriceArry));
	  
	  System.out.println("Lowest Price is:  "+PriceArry[0]);
		
		
		Driver.close();
		
		
	
		
		

	}

}
