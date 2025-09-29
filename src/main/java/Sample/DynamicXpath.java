package Sample;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicXpath {

	public static void main(String[] args) {
		ChromeDriver Driver= new ChromeDriver();
		String Listvalue="7,291";
		String  dyxpath="(//div[@class='DayPicker-Month'])//p[@class=' todayPrice'][text()='%Replace%']";
		String Rdyxpath= dyxpath.replace("%Replace%",Listvalue);
		Driver.findElement(By.xpath(Rdyxpath)).click();
	}

}
