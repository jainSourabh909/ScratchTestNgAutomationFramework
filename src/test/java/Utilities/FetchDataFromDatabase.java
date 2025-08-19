package Utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class FetchDataFromDatabase {
	 public static void main(String[] args) throws SQLException {
	        Connection con=null;
	        Statement myst=null;
	        ResultSet myrs=null;
	        Object obj=null;

	        con= DriverManager.getConnection("jdbc:mysql://localhost:3306/raswini","root","143@Mummy");
	        myst=con.createStatement();
	        myrs= myst.executeQuery("select*from raswini.employee limit 1;");
	        while(myrs.next())
	        {
	        obj=myrs.getString(2);
	        }
	        System.out.println(obj.toString());


	    }

}
