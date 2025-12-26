/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopproject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;


/**
 *
 * @author Ard Al Jood
 */
public class Admin extends person{
   
    private String password;
    private String ID;

    public Admin(String password, String ID, String name, String phone,String choice) {
        super(name, phone,choice);
        this.password = password;
        this.ID = ID;
    }
     public Admin() {
    }

    Admin(String name, String phone) {
          }

    public void setID(String ID) {
        this.ID = ID;
    }

    public void setPassword(String password) {
        this.password = password ;
    }

    public String getID() {
        return ID;
    }

    public String getPassword() {
        return password;
    }
        
    
   @Override
    public void identity(){
            System.out.println("Enter Your ID");
            setID(sc.nextLine());
            System.out.println("Enter Your Password");
              boolean success = false;  

              for (int i = 1; i <= 3; i++) {

              setPassword(sc.nextLine());

               if (getPassword().equals("0000")) {
                   System.out.println("");
               success = true;
               break;   
             } else {
             if (i < 3) { 
            System.out.println("Password is wrong. Try again:");
                 }
                   }
            }
          if (!success) {
          System.out.println("You entered wrong password 3 times! Access denied.");
            }
          }
    public void adminMenu() {
        System.out.println("\n     ADMIN MENU     ");
        System.out.println("1 - Show All Employees");
        System.out.println("2 - Show All Customers");
        System.out.print("Enter choice: ");

        int c = sc.nextInt();
        sc.nextLine();

      switch (c) {
    case 1:
        System.out.println("   EMPLOYEES   ");
        showEmployees();
        break;

    case 2:
        System.out.println("    CUSTOMERS    ");
        showCustomers();
        break;

    default:
        System.out.println("Invalid choice!");
}
    }
private void showEmployees() {
        String sql = "SELECT * FROM Employees";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("EMPLOYEES:");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                                   ", Name: " + rs.getString("name") +
                                   ", Phone: " + rs.getString("phone") +
                                   ", Job: " + rs.getString("job") +
                                   ", Salary: " + rs.getDouble("salary"));
            }

        } catch (Exception e) {
            System.out.println("Error fetching employees: " + e.getMessage());
        }
    }

    private void showCustomers() {
        String sql = "SELECT * FROM Customers";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("CUSTOMERS:");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                                   ", Name: " + rs.getString("name") +
                                   ", Phone: " + rs.getString("phone") +
                                   ", Email: " + rs.getString("email"));
            }

        } catch (Exception e) {
            System.out.println("Error fetching customers: " + e.getMessage());
        }
    }
   public void saveToDatabase() {
    String sql = "INSERT INTO Admin(admin_id,Name, phone) VALUES(?,?, ?)";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {

        pstmt.setString(1,getID());
        pstmt.setString(2, getName());
        pstmt.setString(3, getPhone()); 

        pstmt.executeUpdate();
        System.out.println("Admin saved to database!");

    } catch (Exception e) {
        System.out.println("Error: " + e.getMessage());
    }
   }
}

    


  
   
  
