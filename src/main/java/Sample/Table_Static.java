package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import org.openqa.selenium.*;
public class Table_Static {

	public static void main(String[] args) {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://testautomationpractice.blogspot.com/");
		//1. Find total number of rows in a table
		
		int Rows=Driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		System.out.println("Total Rows in Table are: " +Rows );
		//2. Find total number of columns in a table
		
		int Cols=Driver.findElements(By.xpath("//table[@name='BookTable']//tr/th")).size();
		System.out.println("Total Columns in Table are: " +Cols);
		//3. Read data from specific row and column (Ex. 5th row and 1st column)
		
		String Cell=Driver.findElement(By.xpath("//table[@name='BookTable']//tr[5]/td[1]")).getText();
		System.out.println(Cell);
		//4. Read data from all rows and column
		//Header:
				System.out.println("\nBook Name \t"+"Author \t"+"Subject \t"+"Price \t");
		for(int R=2;R<=Rows; R++) {
			
			for(int C=1; C<=Cols; C++) {
			String Value=Driver.findElement(By.xpath("//table[@name='BookTable']//tr["+R+ "]/td["+C+  "]")).getText();
				System.out.print(Value +"\t");
			}
				System.out.println();	
		}
		//5. Print book names whose author is Mukesh
		
		for(int R1=2;R1<=Rows; R1++) {
			
		String Value1=Driver.findElement(By.xpath("//table[@name='BookTable']//tr["+R1+ "]/td[2]")).getText();	
			if (Value1.equals("Mukesh")) {
				String Books=Driver.findElement(By.xpath("//table[@name='BookTable']//tr["+R1+ "]/td[1]")).getText();
				System.out.println(Books);
			}
				}
		//6. Find the Total Price of all the books
		int Total=0;
		for(int R2=2;R2<=Rows;R2++) {
			String Value2=Driver.findElement(By.xpath("//table[@name='BookTable']//tr["+R2+ "]/td[4]")).getText();
			Total=Total+Integer.parseInt(Value2);
			System.out.println(Value2);
			} System.out.println("Total Price: "+Total);
		
		
		

	}

}
