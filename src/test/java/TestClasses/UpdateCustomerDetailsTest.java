package TestClasses;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import PageClasses.UpdateCustomerPage;
import Utilities.CommonFunctions;
import Utilities.DriverInitialization;
import Utilities.FetchAndWriteDataFromExcel;
import Utilities.GenerateRandomData;

public class UpdateCustomerDetailsTest extends DriverInitialization{
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    static FetchAndWriteDataFromExcel obj1 = new FetchAndWriteDataFromExcel();
    String randomCity = GenerateRandomData.generateRandomCity();
    String randomAddress = GenerateRandomData.generateRandomAddress();


    @Test
	public void updateCustomer() throws IOException, InterruptedException
	{
		LoginTest.loginApplication();
		// Set implicit wait to 10 seconds due to page load
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.xpath(UpdateCustomerPage.ClickEditCustomer())).click();
		driver.findElement(By.cssSelector(UpdateCustomerPage.CustomerId())).sendKeys(obj1.getValueExcel(1, 0));
		driver.findElement(By.xpath(UpdateCustomerPage.submit())).click();
		// Set implicit wait to 10 seconds due to page load
	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	    //scroll down by using js
	    CommonFunctions.scrollBy();
	    WebElement Address = wait.until(ExpectedConditions.elementToBeClickable(By.xpath(UpdateCustomerPage.Address())));
		Address.clear();
		Address.sendKeys(randomAddress);
		WebElement City =driver.findElement(By.xpath(UpdateCustomerPage.City()));
		City.clear();
		City.sendKeys(randomCity);
		driver.findElement(By.xpath(UpdateCustomerPage.submit())).click();
}
}
