package PageClasses;

public class DeleteAccountPage {
	public static String ClickDeleteAccount()
		{
			String DeleteAccount="//a[text()='Delete Account']";
			return DeleteAccount;
		}
	
	public static String AccountNo()
		{
			String AccountNo="td>input[name='accountno']";
			return AccountNo;
		}

	public static String submit()
		{
			String submit="//input[@type='submit']";
			return submit;
		}
}
