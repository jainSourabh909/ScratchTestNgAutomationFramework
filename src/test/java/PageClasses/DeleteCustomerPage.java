package PageClasses;

public class DeleteCustomerPage {
	
	public static String ClickDeleteCustomer()
	{
		String DeleteCustomer="//a[text()='Delete Customer']";
		return DeleteCustomer;
	}

	public static String CustomerId()
		{
			String CustomerId="td>input[name='cusid']";
			return CustomerId;
		}
	
	public static String submit()
		{
			String submit="//input[@type='submit']";
			return submit;
		}

}
