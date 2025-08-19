package TestClasses;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import PageClasses.DeleteAccountPage;
import PageClasses.EditAcccountPage;
import Utilities.AlertHandle;
import Utilities.DriverInitialization;
import Utilities.FetchAndWriteDataFromExcel;

public class DeleteAcountTest extends DriverInitialization{
	
    AlertHandle alertHandler = new AlertHandle();
	static FetchAndWriteDataFromExcel obj2 = new FetchAndWriteDataFromExcel();
    
	@Test
	public void deleteAccount() throws IOException, InterruptedException
	{
		LoginTest.loginApplication();
		// Set implicit wait to 10 seconds due to page load
		driver.findElement(By.xpath(DeleteAccountPage.ClickDeleteAccount())).click();
		// Set implicit wait to 10 seconds due to page load
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.cssSelector(DeleteAccountPage.AccountNo())).sendKeys(obj2.getValueExcel(1, 9));
		driver.findElement(By.xpath(DeleteAccountPage.submit())).click();
		String confirmText = alertHandler.handleConfirmationAlert(driver, true);
		System.out.println(" Delete Acount Alert Text==>"+confirmText);
	}
}
