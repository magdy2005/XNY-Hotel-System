/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopproject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;
/**
 *
 * @author Ard Al Jood
 */
public class room { 
private Scanner sc = new Scanner(System.in);

    private int night;
    private String roomtype;
    private int payment;
   

    // Object from RoomsMap
    private RoomsMap roomsMap = new RoomsMap();

       public room() {
    }

    
    public room(int night, String roomtype, int payment) {
        this.night = night;
        this.roomtype = roomtype;
        this.payment = payment;
    }

       public void setNight(int night) {
        this.night = night;
    }

    public int getNight() {
        return night;
    }
    
    public void setRoomtype(String roomtype) {
        this.roomtype = roomtype;
    }

    public String getRoomtype() {
        return roomtype;
    }

    public void setPayment(int payment) {
        this.payment = payment;
    }

    public int getPayment() {
        return payment;
    }

    public void chooseRoom() {

        System.out.println("Enter the Room Type:");
        System.out.println("A = SINGLE");
        System.out.println("B = DOUBLE");
        System.out.println("C = SUITE");
        System.out.println("D = DELUXE");

        char choice = sc.next().charAt(0);

        switch (choice) {
            case 'A':
            case 'a':
                roomtype = "SINGLE";
                System.out.println("SINGLE ROOM 500$/NIGHT");
                break;

            case 'B':
            case 'b':
                roomtype = "DOUBLE";
                System.out.println("DOUBLE ROOM 800$/NIGHT");
                break;

            case 'C':
            case 'c':
                roomtype = "SUITE";
                System.out.println("SUITE ROOM 1000$/NIGHT");
                break;

            case 'D':
            case 'd':
                roomtype = "DELUXE";
                System.out.println("DELUXE ROOM 1500$/NIGHT");
                break;

            default:
                System.out.println("Invalid room type!");
                return;
        }

        System.out.print("How many nights? ");
        night = sc.nextInt();
        
     String result = roomsMap.bookRoom(roomtype);
       
    
        calculatePayment();

        System.out.println("Total Cost = " + payment + "$");
        System.out.println(result);
    }


    private void calculatePayment() {

        switch (roomtype) {
            case "SINGLE":
                payment = night * 500;
                break;
            case "DOUBLE":
                payment = night * 800;
                break;
            case "SUITE":
                payment = night * 1000;
                break;
            case "DELUXE":
                payment = night * 1500;
                break;
        }
    }

    public void saveToDatabase() {

        String sql = "INSERT INTO ROOMSS (nights, roomtype, payment,room_id) VALUES (?,?,?,?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, getNight());
            pstmt.setString(2,getRoomtype());
            pstmt.setInt(3,getPayment());
            pstmt.setInt(4,roomsMap.getRoomID());

            pstmt.executeUpdate();

            System.out.println("Room saved to database successfully.");

        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }
}
