package Sample;

import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Captch_Solve_byWait {

	public static void main(String[] args) throws InterruptedException {

		ChromeOptions op= new ChromeOptions();
		op.addArguments("--Start-Maximized");
		op.setExperimentalOption("excludeSwitches",new String[] {"enable-automation"});
		ChromeDriver Driver = new ChromeDriver(op);
		Driver.get("https://seleniumbase.io/apps/turnstile");
		
		//Thread.sleep(5000);
		
		Actions act = new Actions(Driver);
		
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).build().perform();
		Thread.sleep(5000);
		act.keyDown(Keys.SPACE).keyUp(Keys.SPACE).build().perform();

	}

}
