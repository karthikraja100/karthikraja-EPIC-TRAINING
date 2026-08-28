package database;
import java.sql.*;

public class Jdbc {
	public static void main(String args[]) throws SQLException{
		Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/mama", "root", "Karthi@12345");
		Statement s=conn.createStatement();
		
		s.executeUpdate("CREATE TABLE IF NOT EXISTS user (id INT PRIMARY KEY,name VARCHAR(20)");
		s.executeUpdate("INSERT INTO user VALUES (1,'Alice'),(2,'Bob'),(3,'Charlie')");
		
		display(s);
		
		int d=s.executeUpdate("DELETE FROM user WHERE name='Alice'");
		System.out.println("rows deleted:"+d);
		
	}
	
	public static void display(Statement s) throws SQLException {
		ResultSet rs=s.executeQuery("SELECT * FROM user");
		while(rs.next()) {
			System.out.println(rs.getInt("id")+"|"+rs.getString("name"));
		}
		
	}
}
