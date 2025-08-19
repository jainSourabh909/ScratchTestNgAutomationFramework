package PageClasses;

public class UpdateCustomerPage {
	
	public static String ClickEditCustomer()
	{
		String ClickEditCustomer="//a[text()='Edit Customer']";
		return ClickEditCustomer;
	}
	
	public static String CustomerId()
	{
		String CustomerId="td>input[name='cusid']";
		return CustomerId;
	}
	
	public static String Address()
	{
		String Address="//td[text()='Address']//following-sibling::td/textarea";
		return Address;
	}
	
	public static String City()
	{
		String City="//td[text()='City']//following-sibling::td/input";
		return City;
	}
	
	public static String State()
	{
		String State="///td[text()='State']//following-sibling::td/input";
		return State;
	}
	
	public static String Pin()
	{
		String Pin="//td[text()='PIN']//following-sibling::td/input";
		return Pin;
	}
	
	public static String submit()
	{
		String submit="//input[@type='submit']";
		return submit;
	}

}
