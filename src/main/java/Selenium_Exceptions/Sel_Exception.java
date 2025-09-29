package Selenium_Exceptions;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class Sel_Exception {

	public static void main(String[] args) {

		ChromeOptions Options = new ChromeOptions();
		Options.addArguments("--Start-Maximized");
		Options.setExperimentalOption("excludeSwitches", new String[] {"enable-automation"});
		ChromeDriver Driver = new ChromeDriver(Options);
		
		Driver.get("https://www.bescom.co.in/bescom/main/home");
		
		//1. NoSuchElement
		//Element not found in the DOM
		//Driver.findElement(By.cssSelector("#MyTest"));
		//Handled by 1. try catch block
		try {
			Driver.findElement(By.cssSelector("#MyTest"));
		} catch (NoSuchElementException e) {
			System.out.println("Not able get Element in DOM: "+e.getMessage());
		}

	}

}
