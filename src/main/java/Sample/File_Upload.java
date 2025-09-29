package Sample;

import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.*;

public class File_Upload {

	public static void main(String[] args) {
		
		WebDriver Driver= new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://davidwalsh.name/demo/multiple-file-upload.php");
		
		WebElement Upload= Driver.findElement(By.xpath("//input[@id='filesToUpload']"));
		Upload.sendKeys("D:\\PER\\QA Study Documents\\Excel data sheet.xlsx");
		Upload.sendKeys("D:\\PER\\QA Study Documents\\Library API.docx");
		
		
		int Filecount=Driver.findElements(By.xpath("//main[@id='main']//li")).size();
		
		System.out.println("No. of Uploaded Files: "+Filecount);
		
		
		List<WebElement> Fil=Driver.findElements(By.xpath("//main[@id='main']//li"));
		
		for (WebElement F:Fil) {
			
			System.out.println(F.getText());
		}
		
		System.out.println("\n");
		
		for (int i=1; i<=Filecount; i++) {
			
			String File =Driver.findElement(By.xpath("//main[@id='main']//li["+i+"]")).getText();
			
			System.out.println(File);
			
		}
		
		
		
		
		
		
		

	}

}
