package PageClasses;

public class NewAccountPage {
	
	public static String ClickNewAccount()
	
	{
		String NewAccount="//a[text()='New Account']";
		return NewAccount;
	}
	
	public static String CustomerId()
	{
		String CustomerId="td>input[name='cusid']";
		return CustomerId;
	}
	
	public static String AccountType()
	{
		String AccountType="td>select[name='selaccount']";
		return AccountType;
	}
	
	public static String InitialDeposit()
	{
		String InitialDeposit="td>input[name='inideposit']";
		return InitialDeposit;
	}
	
	public static String submit()
		{
			String submit="//input[@type='submit']";
			return submit;
		}
	
	public static String AccountStatus()
	{
		String AccountStatus="p.heading3";
		return AccountStatus;
	}
	
	public static String fetchAccountNo()
	{
		String fetchAccountNo="//td[text()='Account ID']//following-sibling::td";
		return fetchAccountNo;
	}
	
}
