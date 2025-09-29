package Sample;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.*;

public class Xpath {

	public static void main(String[] args) {
		WebDriver Driver= new ChromeDriver();
		Driver.manage().window().maximize();
		//Driver.get("https://www.amazon.in/");
		
		String URL="https://www.amazon.in/";
		Driver.get(URL);
		
		
		//XPath:
		
		//1. Absolute XPath
		///html/body/div[1]/header/div/div[1]/div[2]/div/form/div[2]/div[1]/input
					Driver.findElement(By.xpath
							
							("//input[@id='twotabsearchtextbox']")).sendKeys("Mobile");
					//("/html/body/div[1]/header/div/div[1]/div[2]/div/form/div[2]/div[1]/input")).sendKeys("Mobile");
		//2.1 Relative XPath -Automatically
				/*	Driver.findElement(By.xpath
							("//*[@id=\"twotabsearchtextbox\"]")).sendKeys("Mobile");*/
					
		//2.2 Relative XPath - Manually or Own
				//Syntax:
				//	1. //tagname[@attribute='value'] 
				/*	Driver.findElement(By.xpath
							("//input[@aria-label='Search Amazon.in']")).sendKeys("Mobile");	*/
				
				//2. //*[@attribute='value']
				/*	Driver.findElement(By.xpath
							("//*[@aria-label='Search Amazon.in']")).sendKeys("Mobile");*/
					
				//3. Multi Attribute
					//  //tagname[@attribute1='value'][@attribute2='value']
				/*	Driver.findElement(By.xpath
							("//*[@aria-label='Search Amazon.in'][@name='field-keywords']")).sendKeys("Mobile");*/
	
				//4. Multi Attribute with "and" operator
				/*	Driver.findElement(By.xpath
							("//*[@aria-label='Search Amazon.in' and @name='field-keywords']")).sendKeys("Mobile");*/
					
				//5. Multi Attribute with  "or" operator
				/*	Driver.findElement(By.xpath
							("//*[@aria-label='Search Amazon.in xyz' or @name='field-keywords']")).sendKeys("Mobile");*/	
		
				//6. XPath with inner text Syntax: //a[text()='inner text']	
				/*	Driver.findElement(By.xpath
							("//a[text()='Mobiles']")).click();*/
				//6. text() not works use normalize-space
					/*
					  //span/a[normalize-space()='Forex']
					 */
					
		
				//7. Xpath with Contains Syntax //input[contains(@attribute, 'value')]
				/*	Driver.findElement(By.xpath
							("//input[contains(@placeholder,'Amazon.in')]")).sendKeys("Mobile");*/
					
				//8. Xpath with start-with() Syntax //input[starts-with(@attribute, 'value')]
			/*	Driver.findElement(By.xpath
							("//input[starts-with(@placeholder,'Search')]")).sendKeys("Mobile");*/
					
				//9. Chained XPath
				/*	Driver.findElement(By.xpath
							("//*[@id=\"navFooter\"]/div[4]/table/tbody/tr[1]/td[3]/a")).click();*/
				//10. Xpath- to get the Parent element
			/*	Driver.findElement(By.xpath
						("//img[@alt=\"Women's Clothing\"]/parent::*")).click();*/
				
				//Current item:
				/*Driver.findElement(By.xpath
						("//input[@id='ap_phone_number']")).sendKeys("1234567890");*/
			//	Driver.findElement(By.xpath
				//		("//input[@id='ap_customer_name']")).sendKeys("Muralikrishna XS");
				
			
				//Following item:
			/*	Driver.findElement(By.xpath
						("//input[@id='ap_phone_number']/following::input")).sendKeys("1234567890");*/
			//	Driver.findElement(By.xpath
					//	("//input[@id='ap_customer_name']/following::input")).sendKeys("1234567890");
				//Driver.findElement(By.xpath
					//	("//input[@id='ap_customer_name']/following::input[2]")).sendKeys("1234567890");
				
				//Preceding item:--not working
			/*	Driver.findElement(By.xpath
						("//input[@id='ap_phone_number']/preceding::input")).sendKeys("123456");*/
				
				
				///Multi Attributes
			//	Driver.findElement(By.xpath
						//("//input[@id='ap_phone_number' and @placeholder='Mobile number']")).sendKeys("123456");
				
				
			
				
				
		
		
		
					
					
					
		
					
	}

}
