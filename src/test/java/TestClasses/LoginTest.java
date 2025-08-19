package TestClasses;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import PageClasses.LoginPage;
import Utilities.AlertHandle;
import Utilities.DbConnection;
import Utilities.DriverInitialization;
import Utilities.FetchAndWriteDataFromExcel;
import Utilities.FetchDataFromPropertyFile;

public class LoginTest extends DriverInitialization {
	
	

    static FetchAndWriteDataFromExcel ex1 = new FetchAndWriteDataFromExcel();
    static String username = FetchDataFromPropertyFile.readDataFromProperty().getProperty("username");
    static String password = FetchDataFromPropertyFile.readDataFromProperty().getProperty("password");

    String invalid_username = FetchDataFromPropertyFile.readDataFromProperty().getProperty("invalid_username");
    String invalid_password = FetchDataFromPropertyFile.readDataFromProperty().getProperty("invalid_password");
    AlertHandle alertHandler = new AlertHandle();
    
    @DataProvider(name = "dbData")
    public Object[][] getDataFromDB() {
        List<String[]> list = DbConnection.getCustomerData();
        Object[][] data = new Object[list.size()][2];

        for (int i = 0; i < list.size(); i++) {
            data[i][0] = list.get(i)[0]; // username
            data[i][1] = list.get(i)[1]; // password
        }
        return data;
    }


    @Test(groups = "ValidLogin")
    public static void loginApplication() throws IOException, InterruptedException {
        driver.findElement(By.xpath(LoginPage.enterUserID())).sendKeys(username);
        driver.findElement(By.xpath(LoginPage.enterPassword())).sendKeys(password);
        driver.findElement(By.xpath(LoginPage.loginBtn())).click();
    }

   
    @Test(groups = "InvalidLogin")
    public void invalidUsername() throws IOException, InterruptedException {
        driver.findElement(By.xpath(LoginPage.enterUserID())).sendKeys(invalid_username);
        driver.findElement(By.xpath(LoginPage.enterPassword())).sendKeys(password);
        driver.findElement(By.xpath(LoginPage.loginBtn())).click();
        Thread.sleep(3000);
        String alertText = alertHandler.handleSimpleAlert(driver);
        Assert.assertEquals(alertText, "User or Password is not valid");
    }

    @Test(groups = "InvalidLogin")
    public void invalidPassword() throws IOException, InterruptedException {
        driver.findElement(By.xpath(LoginPage.enterUserID())).sendKeys(username);
        driver.findElement(By.xpath(LoginPage.enterPassword())).sendKeys(invalid_password);
        driver.findElement(By.xpath(LoginPage.loginBtn())).click();
        Thread.sleep(3000);
        String alertText = alertHandler.handleSimpleAlert(driver);
        Assert.assertEquals(alertText, "User or Password is not valid");
    }
    
    @Test(groups = "InvalidLogin",retryAnalyzer=Utilities.RetryExecution.class,dataProvider = "dbData")
    public void emptyFields(String username_from_db, String password_from_db) throws IOException, InterruptedException {
        System.out.println("Username: " + username_from_db + " | Password: " + password_from_db);
        driver.findElement(By.xpath(LoginPage.enterUserID())).sendKeys("");
        driver.findElement(By.xpath(LoginPage.enterPassword())).sendKeys("");
        driver.findElement(By.xpath(LoginPage.loginBtn())).click();
        Thread.sleep(3000);
        String alertText = alertHandler.handleSimpleAlert(driver);
        Assert.assertEquals(alertText, "valid");
    }
    
}
