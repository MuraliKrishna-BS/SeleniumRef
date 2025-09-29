package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import org.openqa.selenium.*;

public class Table_Dynamic_Pagination_A1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		
		Driver.get("https://testautomationpractice.blogspot.com/");
		
		
		int Pages= Driver.findElements(By.xpath("//ul[@class='pagination']/li")).size();
		int Rows=Driver.findElements(By.xpath("//div[@class='table-container']//table/tbody/tr")).size();
		System.out.println("No of Page/s in Table: \n"+Pages);
		System.out.println("No of Rows in Table: \n"+Rows);
		System.out.println("Table Data:");
		
		for(int P=1;P<=Pages; P++) {
			
		if(P>1) {
			
			Driver.findElement(By.xpath("//ul[@class='pagination']/li["+P+"]")).click();
			Thread.sleep(Duration.ofSeconds(1));
		}
		
	for(int R=1;R<=Rows; R++) {
			
		String ID=	Driver.findElement(By.xpath("//div[@class='table-container']//table/tbody/tr["+R+"]/td[1]")).getText();
		String Name=Driver.findElement(By.xpath("//div[@class='table-container']//table/tbody/tr["+R+"]/td[2]")).getText();
		String Price=Driver.findElement(By.xpath("//div[@class='table-container']//table/tbody/tr["+R+"]/td[3]")).getText();
		Driver.findElement(By.xpath("//div[@class='table-container']//table/tbody/tr["+R+"]/td[4]/input")).click();
		//Thread.sleep(Duration.ofSeconds(2));
	    boolean Status= Driver.findElement(By.xpath("//div[@class='table-container']//table/tbody/tr["+R+"]/td[4]/input")).isSelected();
		
		
		System.out.println(ID+"\t"+Name+"\t"+Price+"\t"+Status);
		
		}
		
		}
		
		
		
		Driver.close();
		
	}

}
