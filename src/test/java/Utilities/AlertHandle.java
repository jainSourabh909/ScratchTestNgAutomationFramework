package Utilities;

import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;

public class AlertHandle {

	//String simpleText = alertHandler.handleSimpleAlert(driver);
	// Handle simple alert: just accept it
	public String handleSimpleAlert(WebDriver driver) {
	    Alert alert = driver.switchTo().alert();
	    String alertText = alert.getText();
	    alert.accept(); // Click OK
	    return alertText;
	}
	
	//String confirmText = alertHandler.handleConfirmationAlert(driver, true);
	// Handle confirmation alert: choose to accept or dismiss
	public String handleConfirmationAlert(WebDriver driver, boolean accept) {
	    Alert alert = driver.switchTo().alert();
	    String alertText = alert.getText();
	    if (accept) {
	        alert.accept(); // Click OK
	    } 
	    else {
	        alert.dismiss(); // Click Cancel
	    }
	    return alertText;
	}
	
	
	//String promptText = alertHandler.handlePromptAlert(driver, "Hello", true);
	// Handle prompt alert: send input text, then accept or dismiss
	public String handlePromptAlert(WebDriver driver, String inputText, boolean accept) {
	    Alert alert = driver.switchTo().alert();
	    String alertText = alert.getText();
	    alert.sendKeys(inputText); // Send text to prompt
	    if (accept) {
	        alert.accept();
	    } 
	    else {
	        alert.dismiss();
	    }
	    return alertText;
	}
}