package Utilities;

import java.util.Random;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class CommonFunctions extends DriverInitialization{
	
	public static void scrollBy() {
        System.out.println("Inside scrollBy method");
        //it is used to Scroll down the page
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
        jsExecutor.executeScript("window.scrollBy(0, 900)");
	 	
	}
	
}
