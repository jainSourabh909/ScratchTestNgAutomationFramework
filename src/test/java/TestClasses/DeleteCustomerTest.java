package TestClasses;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import PageClasses.DeleteAccountPage;
import PageClasses.DeleteCustomerPage;
import PageClasses.UpdateCustomerPage;
import Utilities.AlertHandle;
import Utilities.DriverInitialization;
import Utilities.FetchAndWriteDataFromExcel;

public class DeleteCustomerTest extends DriverInitialization{
	
	DeleteCustomerTest(){
		super();
	}
	static FetchAndWriteDataFromExcel obj3 = new FetchAndWriteDataFromExcel();
    AlertHandle alertHandler = new AlertHandle();

	@Test
	public void deleteCustomer() throws IOException, InterruptedException
	{
    	
		LoginTest.loginApplication();
		// Set implicit wait to 10 seconds due to page load
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath(DeleteCustomerPage.ClickDeleteCustomer())).click();
		// Set implicit wait to 10 seconds due to page load
		driver.findElement(By.cssSelector(DeleteCustomerPage.CustomerId())).sendKeys(obj3.getValueExcel(1, 0));
		driver.findElement(By.xpath(DeleteCustomerPage.submit())).click();
		String confirmText = alertHandler.handleConfirmationAlert(driver, true);
		System.out.println("Delete Customer Alert Text==>"+confirmText);
		String simpleText = alertHandler.handleSimpleAlert(driver);
		System.out.println("Text==>"+simpleText);
		
		
		
	}
}



