package TestClasses;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import PageClasses.EditAcccountPage;
import PageClasses.NewAccountPage;
import Utilities.DriverInitialization;
import Utilities.FetchAndWriteDataFromExcel;

public class EditAcccountTest extends DriverInitialization{
	
    static FetchAndWriteDataFromExcel obj2 = new FetchAndWriteDataFromExcel();
    
	@Test
	public void editAccount() throws IOException, InterruptedException
	{
		LoginTest.loginApplication();
		// Set implicit wait to 10 seconds due to page load
		driver.findElement(By.xpath(EditAcccountPage.ClickEditAccount())).click();
		// Set implicit wait to 10 seconds due to page load
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.cssSelector(EditAcccountPage.AccountNo())).sendKeys(obj2.getValueExcel(1, 9));
		driver.findElement(By.xpath(EditAcccountPage.submit())).click();
	}
}








