package Excel_Data;


import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import ExcelDataCall_Method.ExcelData1;

import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.*;





public class Form_Excel {

	public static void main(String[] args) throws InterruptedException, IOException {
		
		String ExcelPathValue ="D:\\PER\\QA Study Documents\\Excel data sheet.xlsx";
		String SheetName= "Form";
		String TestCaseHeader= "TestCase";
		String TestCaseName="Sample1";
		int TestCaseNumericName = 0;
		ArrayList XData=ExcelData1.ExcelData(ExcelPathValue, SheetName, TestCaseHeader, TestCaseName, TestCaseNumericName);
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://dev.automationtesting.in/form");
		JavascriptExecutor Js = (JavascriptExecutor)Driver;
		Js.executeScript("window.scrollBy(0,300)", "");
		//Js.executeScript("document.body.style.zoom='80%'");*/
		
		//HashMap<String, Object> jsonMap = new HashMap<>();
		
		System.out.println("Data from Xle: "+XData.get(2));
		
		
		
		String FName =        "GaganDeep";
		String LName = "BM";
		String Add = "Bangalore, Karnataka, India";
		String Eadd = "test123@xyz.com";
		String PNo = "1234567890";
		String Lg = "English";
		String Skl = "Android";
		String Cpas = "GaganDeep";
		
		//Form filling
		Driver.findElement(By.xpath("//input[@placeholder='First Name']")).sendKeys(FName);
		Driver.findElement(By.xpath("//input[@placeholder='Last Name']")).sendKeys(LName);
		Driver.findElement(By.xpath("//textarea[@name='address']")).sendKeys(Add);
		Driver.findElement(By.xpath("//input[@placeholder='Email address']")).sendKeys(Eadd);
		Driver.findElement(By.xpath("//input[@placeholder='Phone number']")).sendKeys(PNo);
		
		Driver.findElement(By.xpath("//label[@id='demo-radio-buttons-group-label']/following-sibling::div/label[2]/span/input")).click();
		Thread.sleep(Duration.ofSeconds(2));
		Js.executeScript("window.scrollBy(0,600)", "");
		
		Driver.findElement(By.xpath("//input[@value='automation_testing']")).click();
		
		//Language Selection
		Driver.findElement(By.xpath("//div[@id='multiple-chip']")).click();
		List <WebElement> Language=Driver.findElements(By.xpath("//ul[@role='listbox']/li"));
		for (WebElement Lan:Language) {
			if(Lan.getText().equals(Lg)) {
				Lan.click();break;
			}}
		Actions Act = new Actions(Driver);
		Act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		Thread.sleep(Duration.ofSeconds(2));
		Js.executeScript("window.scrollBy(0,900)", "");
		//Skill Selection
		Driver.findElement(By.xpath("//div[@id='demo-simple-select']")).click();
		List <WebElement> Skill=Driver.findElements(By.xpath("//ul[@role='listbox']/li"));
		for (WebElement Sk:Skill) {
			if(Sk.getText().equals(Skl)) {
				Sk.click();break;
			}}
		Thread.sleep(Duration.ofSeconds(3));
		//Js.executeScript("window.scrollBy(0,1000)", "");
		//Js.executeScript("window.scrollBy(0, document.body.scrollHeight)");
		//Driver.findElement(By.xpath("//div[@id='country-select']")).click();
		Js.executeScript("document.body.style.zoom='50%'");
		Thread.sleep(Duration.ofSeconds(3));
		Driver.findElement(By.xpath("//input[@placeholder='Confirm Password']")).sendKeys(Cpas);
		Act.keyDown(Keys.TAB).keyUp(Keys.TAB).keyDown(Keys.ENTER).keyUp(Keys.ENTER).perform();
		Thread.sleep(Duration.ofSeconds(3));
		Js.executeScript("document.body.style.zoom='100%'");*/
	}

}
