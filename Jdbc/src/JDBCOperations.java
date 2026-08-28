import java.sql.*;
public class JDBCOperations {
// Database URL, username, and password
static final String DB_URL = "jdbc:mysql://127.0.0.1:3306/testdb";
static final String USER = "root";
static final String PASS = "Karthi@12345";
public static void main(String[] args) {
Connection connection = null;
Statement statement = null;
try {
// Step 1: Register JDBC Driver
Class.forName("com.mysql.cj.jdbc.Driver");

// Step 2: Open Connection
connection = DriverManager.getConnection(DB_URL, USER, PASS);
System.out.println("Connected to the database...");

// Step 3: Create Statement
statement = connection.createStatement();

// Step 4: Create Table
String createTableSQL = "CREATE TABLE IF NOT EXISTS Employees (" +
"ID INT AUTO_INCREMENT PRIMARY KEY, " +
"Name VARCHAR(50), " +
"Age INT, " +
"Department VARCHAR(50))";
statement.executeUpdate(createTableSQL);
System.out.println("Table 'Employees' created or already exists.");


// Step 5: Insert Records
String insertSQL = "INSERT INTO Employees (Name, Age, Department) VALUES " +
"('Alice', 30, 'HR'), " +
"('Bob', 25, 'IT'), " +
"('Charlie', 35, 'Finance')";
int rowsInserted = statement.executeUpdate(insertSQL);
System.out.println(rowsInserted + " records inserted.");

// Step 6: List Records
System.out.println("Listing records...");
String selectSQL = "SELECT * FROM Employees";
ResultSet resultSet = statement.executeQuery(selectSQL);

while (resultSet.next()) {
System.out.println("ID: " + resultSet.getInt("ID") +
", Name: " + resultSet.getString("Name") +
", Age: " + resultSet.getInt("Age") +
", Department: " + resultSet.getString("Department"));
}

// Step 7: Delete Record
String deleteSQL = "DELETE FROM Employees WHERE Name = 'Alice'";
int rowsDeleted = statement.executeUpdate(deleteSQL);
System.out.println(rowsDeleted + " record(s) deleted.");

// Step 8: List Records After Deletion
System.out.println("Listing records after deletion...");
resultSet = statement.executeQuery(selectSQL);

while (resultSet.next()) {
System.out.println("ID: " + resultSet.getInt("ID") +


", Name: " + resultSet.getString("Name") +
", Age: " + resultSet.getInt("Age") +
", Department: " + resultSet.getString("Department"));
}
// Close ResultSet
resultSet.close();

} catch (SQLException se) {
se.printStackTrace();
} catch (Exception e) {
e.printStackTrace();
} finally {
// Step 9: Clean-up Environment
try {
if (statement != null) statement.close();
if (connection != null) connection.close();
} catch (SQLException se) {
se.printStackTrace();
}
}
System.out.println("Goodbye!");
}
}