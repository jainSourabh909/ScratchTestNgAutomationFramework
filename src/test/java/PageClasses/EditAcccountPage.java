package PageClasses;

public class EditAcccountPage {
	
	public static String ClickEditAccount()
		{
			String EditAccount="//a[text()='Edit Account']";
			return EditAccount;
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
