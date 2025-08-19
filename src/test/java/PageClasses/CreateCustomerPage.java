package PageClasses;

public class CreateCustomerPage {
	
	public static String newCust()
	{
		String newCust="//a[text()='New Customer']";
		return newCust;
	}
	
	public static String cusName()
	{
		String cusName="//input[@name='name']";
		return cusName;
	}
	
	public static String gender()
	{
		String gender="//input[@name='rad1' and @value='m']";
		return gender;
	}
	
	public static String dOB()
	{
		String doB="//input[@name='dob']";
		return doB;
	}
	
	
	public static String address()
	{
		String address="//textarea[@name='addr']";
		return address;
	}
	
	public static String city()
	{
		String city="//input[@name='city']";
		return city;
	}
	
	public static String state()
	{
		String state="//input[@name='state']";
		return state;
	}
	
	public static String pin()
	{
		String pin="//input[@name='pinno']";
		return pin;
	}
	
	public static String mobile()
	{
		String mobile="//input[@name='telephoneno']";
		return mobile;
	}
	
	public static String email()
	{
		String email="//input[@name='emailid']";
		return email;
	}
	
	public static String password()
	{
		String password="//input[@name='password']";
		return password;
	}
	
	
	public static String submit()
	{
		String submit="//input[@type='submit']";
		return submit;
	}
	
	public static String getCustId()
	{
		String CustId="//td[text()='Customer ID']//following-sibling::td";
		return CustId;
	}
	
	public static String getCustName()
	{
		String CustName="//td[text()='Customer Name']//following-sibling::td";
		return CustName;
	}
	
	public static String getGender()
	{
		String Gender="//td[text()='Gender']//following-sibling::td";
		return Gender;
	}
	
	public static String getBirthdate()
	{
		String Birthdate="//td[text()='Birthdate']//following-sibling::td";
		return Birthdate;
	}
	
	public static String getAddress()
	{
		String Address="//td[text()='Address']//following-sibling::td";
		return Address;
	}
	
	public static String getCity()
	{
		String City="//td[text()='City']//following-sibling::td";
		return City;
	}
	
	public static String getState()
	{
		String State="//td[text()='State']//following-sibling::td";
		return State;
	}
	
	public static String getPin()
	{
		String Pin="//td[text()='Pin']//following-sibling::td";
		return Pin;
	}
	
	public static String getMobileNo()
	{
		String MobileNo="//td[text()='Mobile No.']//following-sibling::td";
		return MobileNo;
	}
	
	public static String getEmail()
	{
		String Email="//td[text()='Email']//following-sibling::td";
		return Email;
	}
	
	
	
	
	

}
