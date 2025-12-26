/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopproject;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 *
 * @author Ard Al Jood
 */
public class DatabaseConnection {
    public static Connection getConnection() {
         Connection conn = null;

        try {

            Class.forName("org.sqlite.JDBC");
            String url = "jdbc:sqlite:D:/oppproject.db";
            conn = DriverManager.getConnection(url);
            System.out.println("Connected to SQLite database!");
        } catch (ClassNotFoundException e) {
            System.out.println("SQLite JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Connection Error: " + e.getMessage());
        }

        return conn;
    }
    public static int getLastInsertedId(String tableName) {
    int id = 0;
    String sql = "SELECT last_insert_rowid()"; 
    try (Connection conn = getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql);
         ResultSet rs = pstmt.executeQuery()) {
        if (rs.next()) {
            id = rs.getInt(1);
        }
    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }
    return id;
}

    }

