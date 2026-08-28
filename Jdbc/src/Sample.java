import java.sql.*;

public class Sample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url="jdbc:mysql://127.0.0.1:3306/karthi";
		String username="root";
		String password="Karthi@12345";
		try{
			Connection connect = DriverManager.getConnection(url,username,password);
			System.out.println("Connection Success");
			Statement sql = connect.createStatement();
			String Selectquery ="SELECT * FROM employee where age >25";
			ResultSet res = sql.executeQuery(Selectquery);
			while(res.next()){
			System.out.print(res.getString("last_name"));
			System.out.print(" : ");
			System.out.println(res.getString("department"));
			}
			System.out.print(res);
			}catch(Exception se){
			se.printStackTrace();
			}
	}
}
