/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopproject;
import java.sql.Connection;
/**
 *
 * @author Ard Al Jood
 */
public class Test {
 public static void main(String[] args) {
        Connection conn = DatabaseConnection.getConnection();
        if (conn != null) {
            System.out.println("Database is working!");
        } else {
            System.out.println("Database NOT connected!");
        }
    }
   
}
