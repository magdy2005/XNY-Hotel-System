/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopproject;
import java.sql.Connection;
import java.sql.PreparedStatement;


/**
 *
 * @author Ard Al Jood
 */
public class User extends person {
    private String email;
        private RoomsMap roomsMap = new RoomsMap();

    
    public User() {
    }
    
    public User(String email, String name, String phone,String choice) {
        super(name, phone,choice);
        this.email = email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

  @Override
   public void identity(){
           boolean valid = false;
    while (!valid) {
        System.out.println("Enter your E-mail:");
        String input = sc.nextLine();
        if (input.contains("@") && input.contains(".")) {
            setEmail(input);
            valid = true;
        } else {
            System.out.println("Invalid email format. Try again.");
        }
    } 
   }

    public int saveToDatabase() {
    String sql = "INSERT INTO Customer(name, phone, email,room_id) VALUES(?, ?, ?,?)";
    int customerId = 0;
    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        pstmt.setString(1, getName());
        pstmt.setString(2, getPhone());
        pstmt.setString(3, getEmail());
        pstmt.setInt(4, roomsMap.getRoomID());
        
        

        
        pstmt.executeUpdate();
         try (var rs = pstmt.getGeneratedKeys()) {
            if (rs.next()) {
                customerId = rs.getInt(1);
            }
        }

   
        System.out.println("Customer saved to database! ID =" +customerId);

    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }

       return customerId;
}
}
