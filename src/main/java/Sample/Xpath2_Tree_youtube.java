package Sample;
import java.sql.Driver;
import java.util.List;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath2_Tree_youtube {

	public static void main(String[] args) {
		
		WebDriver Driver= new ChromeDriver();
		Driver.manage().window().maximize();
		Driver.get("https://money.rediff.com/gainers/bse/monthly/groupall");
		
		//Self
		String Self= Driver.findElement(By.xpath("//*[@id='leftcontainer']/table/tbody/tr[10]/td[1]/self::td")).getText();
		System.out.println("Self Item Text:  "+Self);
		
		//Parent
		String Parent= Driver.findElement(By.xpath("//*[@id='leftcontainer']/table/tbody/tr[10]/td[1]/parent::tr")).getText();
		System.out.println("Parent Item Text:  "+Parent);
		List <WebElement> Parentlist=Driver.findElements(By.xpath("//*[@id='leftcontainer']/table/tbody/tr[10]/td[1]/parent::tr/child::td"));
		System.out.println("Parent's childs count:  "+Parentlist.size());
		System.out.println("Parentlist 3rd child :  "+Parentlist.get(2).getText());
		
		//Child
		String Child= Driver.findElement(By.xpath("//*[@id='leftcontainer']/table/tbody/tr[10]/td[1]/child::a")).getText();
		System.out.println("Child Item Text:  "+Child);
		
		//Ancestor (Parent's Parent)
		String Ancestor= Driver.findElement(By.xpath("//*[@id='leftcontainer']/table/tbody/tr[10]/td[1]/ancestor::tr")).getText();
		System.out.println("Ancestor Item Text:  "+Ancestor);
	List<WebElement>	Ancestor1= Driver.findElements(By.xpath("//*[@id='leftcontainer']/table/tbody/tr[10]/td[1]/ancestor::tr/child::td"));
	System.out.println(Ancestor1.size());
	System.out.println("Ancestor1 1st child :  "+Ancestor1.getFirst().getText());	
		
		//Descendant (Child's Child)
	List<WebElement> Descendant= Driver.findElements(By.xpath("//*[@id='leftcontainer']/table/tbody/tr[10]/td[1]/ancestor::tr/descendant::td"));
	System.out.println("Descendant Item Text:  "+Descendant.size());
	for(int i=0; i<Descendant.size(); i++) {
		System.out.println(" " +(i+1)+" Descendent Element:"+Descendant.get(i).getText());
	}
	
	//following
	List<WebElement> following= Driver.findElements(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/tr[1392]/td[1]/a/following::td"));
	System.out.println("Descendant Item Text:  "+following.size());
	for(int i=0; i<following.size(); i++) {
		System.out.println(" " +(i+1)+" following Element:"+following.get(i).getText());
	}
	
	//preceding
	List<WebElement> preceding= Driver.findElements(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/tr[3]/td[1]/a/preceding::tr"));
	System.out.println("preceding Item Text:  "+preceding.size());
	for(int i=0; i<preceding.size(); i++) {
		System.out.println(" " +(i+1)+". following Element:"+preceding.get(i).getText());
	}
	//following-sibling

	List<WebElement> fsibling= Driver.findElements(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/tr[1392]/td[1]/following-sibling::td"));
	System.out.println("following-sibling Item Text:  "+fsibling.size());
	String sibling= Driver.findElement(By.xpath("//*[@id='leftcontainer']/table/tbody/tr[1392]/td[1]")).getText();
	System.out.println("Following Siblings of:  "+sibling);
	for(int i=0; i<fsibling.size(); i++) {
		System.out.println(" " +(i+1)+" following Element:"+fsibling.get(i).getText());
	}
	
	//preceding-sibling
	List<WebElement> psibling= Driver.findElements(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/tr[1392]/td[5]/font/parent::td/preceding-sibling::td"));
	System.out.println("preceding-sibling Item Text:  "+psibling.size());
	String sibling1= Driver.findElement(By.xpath("//*[@id=\"leftcontainer\"]/table/tbody/tr[1392]/td[5]/font")).getText();
	System.out.println("Preceding Siblings of:  "+sibling1);
	for(int i=0; i<psibling.size(); i++) {
		System.out.println(" " +(i+1)+" Preceding Element:"+psibling.get(i).getText());
	}
	
	
	
		Driver.close();

	}

	
	
	
}
