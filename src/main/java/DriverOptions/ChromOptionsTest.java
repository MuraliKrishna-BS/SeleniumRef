package DriverOptions;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class ChromOptionsTest {
	
	public static void main(String args[]) {
		
ChromeOptions option = new ChromeOptions();
		
		//1. Headless : used in CICD Pipeline
		//option.addArguments("---Headless");
		
		//2. Start-Maximized : by default screen will load with maximized window
		option.addArguments("--Start-Maximized");
		
		//3. Disable-Extentions : Not Getting this option
		//option.addArguments("--disable-extensions");
		
		//4. Diable-Infobars (Chrome is being controlled by automated test software)
		option.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
		
		
		//5. Incognito Browser
		option.addArguments("--Incognito");
		
		ChromeDriver Driver = new ChromeDriver(option);
		Driver.manage().window().setSize(new Dimension(500,700));
	
		
		Driver.get("https://practice-automation.com");
		System.out.println("Page Title: "+Driver.getTitle());
		
	}
		
	}


