package Utilities;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
public class DbConnection {

	    private static final String URL = "jdbc:mysql://localhost:3306/myDB";
	    private static final String USER = "root";
	    private static final String PASSWORD = "root";

	    public static List<String[]> getCustomerData() {
	        List<String[]> data = new ArrayList<>();

	        String query = "SELECT username, password FROM Guru99CustomerManagement";

	        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
	             Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(query)) {

	            while (rs.next()) {
	                String username = rs.getString("username");
	                String password = rs.getString("password");
	                data.add(new String[]{username, password});
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }

	        return data;
	    }
	
}

