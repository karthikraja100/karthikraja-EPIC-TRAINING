package lib;

import java.sql.*;
import java.util.*;

class Book {
    String title, author, genre;
    boolean isBorrowed;

    Book(String title, String author, String genre, boolean isBorrowed) {
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.isBorrowed = isBorrowed;
    }
}

public class LibrarySystem {
    static final String URL = "jdbc:mysql://127.0.0.1:3306/library_db";
    static final String USER = "root";
    static final String PASS = "Karthi@12345";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\t\t\tLIBRARY MANAGEMENT\n\t\t\t****************");

        try (Connection conn = DriverManager.getConnection(URL, USER, PASS)) {
            while (true) {
                System.out.println("\n1. Add Book\n2. View All Books\n3. Search by Genre\n4. Borrow Book\n5. Return Book\n6. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1:
                        System.out.print("Enter book title: ");
                        String title = sc.nextLine();
                        System.out.print("Enter author: ");
                        String author = sc.nextLine();
                        System.out.print("Enter genre: ");
                        String genre = sc.nextLine();
                        String insertSQL = "INSERT INTO books (title, author, genre) VALUES (?, ?, ?)";
                        try (PreparedStatement pst = conn.prepareStatement(insertSQL)) {
                            pst.setString(1, title);
                            pst.setString(2, author);
                            pst.setString(3, genre);
                            pst.executeUpdate();
                            System.out.println("Book added!");
                        }
                        break;

                    case 2:
                        String selectAll = "SELECT * FROM books";
                        try (Statement stmt = conn.createStatement(); ResultSet rs = stmt.executeQuery(selectAll)) {
                            if (!rs.isBeforeFirst()) {
                                System.out.println("No books available.");
                            } else {
                                while (rs.next()) {
                                    System.out.println(rs.getString("title") + " by " + rs.getString("author") +
                                            " [Genre: " + rs.getString("genre") + "]" +
                                            (rs.getBoolean("is_borrowed") ? " - borrowed" : ""));
                                }
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Enter genre to search: ");
                        String searchGenre = sc.nextLine();
                        String searchSQL = "SELECT * FROM books WHERE genre = ?";
                        try (PreparedStatement pst = conn.prepareStatement(searchSQL)) {
                            pst.setString(1, searchGenre);
                            ResultSet rs = pst.executeQuery();
                            boolean found = false;
                            while (rs.next()) {
                                System.out.println(rs.getString("title") + " by " + rs.getString("author"));
                                found = true;
                            }
                            if (!found) {
                                System.out.println("No books found in this genre.");
                            }
                        }
                        break;

                    case 4:
                        System.out.print("Enter book title to borrow: ");
                        String btitle = sc.nextLine();
                        String borrowSQL = "UPDATE books SET is_borrowed = TRUE WHERE title = ? AND is_borrowed = FALSE";
                        try (PreparedStatement pst = conn.prepareStatement(borrowSQL)) {
                            pst.setString(1, btitle);
                            int updated = pst.executeUpdate();
                            if (updated > 0) {
                                System.out.println("You have borrowed: " + btitle);
                                System.out.println("!!!Must BE RETURNED WITHININ 10 DAYS TO AVOID PENALTY!!!");
                            } else {
                                System.out.println("Book not available or already borrowed.");
                            }
                        }
                        break;

                    case 5:
                        System.out.print("Enter book title to return: ");
                        String returnTitle = sc.nextLine();
                        System.out.println("No of Days Used:");
                        int days = sc.nextInt();
                        sc.nextLine();
                        if (days > 10) {
                            System.out.println("!!!Late penalty Charged Rs.20!!!");
                        }
                        String returnSQL = "UPDATE books SET is_borrowed = FALSE WHERE title = ? AND is_borrowed = TRUE";
                        try (PreparedStatement pst = conn.prepareStatement(returnSQL)) {
                            pst.setString(1, returnTitle);
                            int returned = pst.executeUpdate();
                            if (returned > 0) {
                                System.out.println("You have returned: " + returnTitle);
                            } else {
                                System.out.println("Book not found or wasn't borrowed.");
                            }
                        }
                        break;

                    case 6:
                        System.out.println("Thank you!");
                        return;

                    default:
                        System.out.println("Invalid choice, try again.");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        sc.close();
    }
}

