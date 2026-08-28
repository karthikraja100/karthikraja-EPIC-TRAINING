package lib;

import java.sql.*;
import java.util.*;

public class LibraryManager {
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/library_db";
    private static final String USER = "root";
    private static final String PASS = "Karthi@12345";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    public static void addBook(String title, String author, String genre) throws SQLException {
        String sql = "INSERT INTO books (title, author, genre) VALUES (?, ?, ?)";
        try (Connection conn = getConnection(); PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, title);
            pst.setString(2, author);
            pst.setString(3, genre);
            pst.executeUpdate();
        }
    }

    public static List<String> getAllBooks() throws SQLException {
        List<String> books = new ArrayList<>();
        String sql = "SELECT * FROM books";
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                books.add(rs.getString("title") + " by " + rs.getString("author") +
                        " [Genre: " + rs.getString("genre") + "]" +
                        (rs.getBoolean("is_borrowed") ? " - borrowed" : ""));
            }
        }
        return books;
    }
}
