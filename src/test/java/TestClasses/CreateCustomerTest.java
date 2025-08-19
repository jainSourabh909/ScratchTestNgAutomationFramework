package TestClasses;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageClasses.CreateCustomerPage;
import Utilities.DriverInitialization;
import Utilities.FetchAndWriteDataFromExcel;
import Utilities.RandomEmailGenerator;

public class CreateCustomerTest extends DriverInitialization  {
    String email1 = RandomEmailGenerator.generateEmail("sourabh", 4);
    String email2 = RandomEmailGenerator.generateEmail("sourabh", 4);


	public static String CustomerID,CustName,Gender,Birthdate,Address,City,Pin,MobileNo,Email;
	
	@DataProvider (name="registerpatientdata")
	public Object[][] dp1() {
        return new Object[][] {
            {"Harry", "17-05-1995", "Lajpat Nagar", "Delhi", "NCR", "700055", "9765423145", email1, "abygUmA"}
            //{"John", "13-04-1993", "Bandra", "Mumbai", "Maharashtra", "300045", "8764423145", email2, "abygUmA"}
        };
    }
	
	
	@Test(dataProvider="registerpatientdata")
	public void createCustomer(String uname,String dob,String add,String city,String state,String pin,String mob,String email,String pwd) throws IOException, InterruptedException
	{
		
		LoginTest.loginApplication();
		driver.findElement(By.xpath(CreateCustomerPage.newCust())).click();
		driver.findElement(By.xpath(CreateCustomerPage.cusName())).sendKeys(uname);
		driver.findElement(By.xpath(CreateCustomerPage.gender())).click();
		driver.findElement(By.xpath(CreateCustomerPage.dOB())).sendKeys(dob);
		driver.findElement(By.xpath(CreateCustomerPage.address())).sendKeys(add);
		driver.findElement(By.xpath(CreateCustomerPage.city())).sendKeys(city);
		driver.findElement(By.xpath(CreateCustomerPage.state())).sendKeys(state);
		driver.findElement(By.xpath(CreateCustomerPage.pin())).sendKeys(pin);
		driver.findElement(By.xpath(CreateCustomerPage.mobile())).sendKeys(mob);
		driver.findElement(By.xpath(CreateCustomerPage.email())).sendKeys(email);
		driver.findElement(By.xpath(CreateCustomerPage.password())).sendKeys(pwd);
		driver.findElement(By.xpath(CreateCustomerPage.submit())).click();
		
		
		// Set implicit wait to 10 seconds due to page load
		Map<String, String> customerData = new HashMap<>();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        customerData.put("CustomerID", driver.findElement(By.xpath(CreateCustomerPage.getCustId())).getText());
        customerData.put("CustName", driver.findElement(By.xpath(CreateCustomerPage.getCustName())).getText());
        customerData.put("Gender", driver.findElement(By.xpath(CreateCustomerPage.getGender())).getText());
        customerData.put("Birthdate", driver.findElement(By.xpath(CreateCustomerPage.getBirthdate())).getText());
        customerData.put("Address", driver.findElement(By.xpath(CreateCustomerPage.getAddress())).getText());
        customerData.put("City", driver.findElement(By.xpath(CreateCustomerPage.getCity())).getText());
        customerData.put("Pin", driver.findElement(By.xpath(CreateCustomerPage.getPin())).getText());
        customerData.put("MobileNo", driver.findElement(By.xpath(CreateCustomerPage.getMobileNo())).getText());
        customerData.put("Email", driver.findElement(By.xpath(CreateCustomerPage.getEmail())).getText());
        System.out.println(customerData);

		Thread.sleep(3);
		FetchAndWriteDataFromExcel.writeCustomerDataToExcel(customerData);
		
	}
		
	
	
	

}
