package TestClasses;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import PageClasses.NewAccountPage;
import PageClasses.UpdateCustomerPage;
import Utilities.DriverInitialization;
import Utilities.FetchAndWriteDataFromExcel;
import Utilities.GenerateRandomData;

public class NewAccountTest extends DriverInitialization{
		
	    static FetchAndWriteDataFromExcel obj2 = new FetchAndWriteDataFromExcel();


		@Test
	    @Parameters({"account_type","initial_deposit"})
		public void newAccount(String account_type,String initial_deposit) throws IOException, InterruptedException
		{
			LoginTest.loginApplication();
			// Set implicit wait to 10 seconds due to page load
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.findElement(By.xpath(NewAccountPage.ClickNewAccount())).click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
			driver.findElement(By.cssSelector(NewAccountPage.CustomerId())).sendKeys(obj2.getValueExcel(1, 0));
			WebElement account_saving=driver.findElement(By.cssSelector(NewAccountPage.AccountType()));
			Select oselect = new Select(account_saving);
			oselect.selectByVisibleText(account_type);
			driver.findElement(By.cssSelector(NewAccountPage.InitialDeposit())).sendKeys(initial_deposit);
			driver.findElement(By.xpath(NewAccountPage.submit())).click();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//			String account_status=driver.findElement(By.cssSelector(NewAccountPage.AccountStatus())).getText();
//			System.out.println("account_status==>"+account_status);
			String account_no=driver.findElement(By.xpath(NewAccountPage.fetchAccountNo())).getText();
			System.out.println(account_no.toString());
			FetchAndWriteDataFromExcel.setValueExcel(0, 9, "ACCOUNT_NO");
			Thread.sleep(2);
			FetchAndWriteDataFromExcel.setValueExcel(1, 9, account_no.toString());
		}
}

