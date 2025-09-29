package Sample;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class SVG_Elements3 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver Driver = new ChromeDriver();
		Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Driver.manage().window().maximize();
		Driver.get("https://www.svgator.com/blog/cool-svg-animation-examples-to-inspire/#hamburger-menus-examples");
		WebElement f1=	Driver.findElement(By.xpath("/html/body/div[1]/div/main/article/div[2]/figure[25]/iframe"));
		Driver.switchTo().frame(f1);
		WebElement t1=	Driver.findElement(By.xpath("//div[@id='output']/div/iframe[@id='result-iframe']"));
		Driver.switchTo().frame(t1);
		//Driver.findElement(By.xpath("//a[@href='/web/index.php/recruitment/viewRecruitmentModule']//*[name()='svg']")).click();
		Thread.sleep(Duration.ofSeconds(2));
		Actions act= new Actions(Driver);
		WebElement admin=Driver.findElement(By.cssSelector("#eZVjOgtvYUN1"));		
		//act.click(); //will not work for SVG elements
		
		act.click(admin).build().perform();
		
		Thread.sleep(Duration.ofSeconds(2));
		Driver.switchTo().defaultContent();
		
	}

}
