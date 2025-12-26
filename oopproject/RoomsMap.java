package oopproject;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class RoomsMap {

    private String[][] hotelRooms = new String[10][20];
    private int roomID;
    private int floor;

    
    public RoomsMap() {
        fillRooms();
    }

    
    public RoomsMap(int roomID, int floor) {
        this.roomID = roomID;
        this.floor = floor;
        fillRooms();
    }

   
    public int getRoomID() {
        return roomID;
    }

    public void setRoomID(int roomID) {
        this.roomID = roomID;
    }

    public int getFloor() {
        return floor;
    }

    public void setFloor(int floor) {
        this.floor = floor;
    }

    
    private void fillRooms() {
        for (int f = 0; f < 10; f++) {
            for (int r = 0; r < 20; r++) {
                if (r < 5)
                    hotelRooms[f][r] = "SINGLE";
                else if (r < 10)
                    hotelRooms[f][r] = "DOUBLE";
                else if (r < 15)
                    hotelRooms[f][r] = "DELUXE";
                else
                    hotelRooms[f][r] = "SUITE";
            }
        }
    }
    public String bookRoom(String type) {
        for (int f = 0; f < 10; f++) {
            for (int r = 0; r < 20; r++) {
                if (!hotelRooms[f][r].equals("EMPTY") && hotelRooms[f][r].equals(type)) {
                    hotelRooms[f][r] = "EMPTY"; 
                    this.roomID = r + 1; 
                    this.floor = f + 1; 
                    return "Room booked ✅\nFloor " + this.floor + " | Room " + this.roomID;
                }
            }
        }
        return "❌ No available rooms for: " + type;
    }
    public void printBookedRoom() {
    System.out.println("Room booked: Floor " + getFloor() + " | Room " + getRoomID());
     }
     
}


