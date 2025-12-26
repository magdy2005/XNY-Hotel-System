/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopproject;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

/**
 *
 * @author Ard Al Jood
 */
public class Employee extends person{
    Scanner sc = new Scanner(System.in);
    private String job;
    private double salary;
    private double bouns;
    private int hour;

    public Employee(String job, double salary, double bouns, int hour, String name, String phone, String choice) {
        super(name, phone, choice);
        this.job = job;
        this.salary = salary;
        this.bouns = bouns;
        this.hour = hour;
    }
    public Employee() {
        
    }
    

    public void setBouns(double bouns) {
        this.bouns = bouns;
    }

    public void setHour(int hour) {
        this.hour = hour;
    }

   

    public void setJob(String job) {
        this.job = job;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setSc(Scanner sc) {
        this.sc = sc;
    }

    public String getJob() {
        return job;
    }

    public double getSalary() {
        return salary;
    }

    public Scanner getSc() {
        return sc;
    }

    public double getBouns() {
        return bouns;
    }

    public int getHour() {
        return hour;
    }
    @Override
    
     public void identity(){
         
         
           System.out.println("Enter job\n A = Supervisor \n B = Receptionist \n C = HouseKeeper ");
           setJob(sc.nextLine().toLowerCase());
           
    System.out.println("Enter Number of Hours");
    setHour(sc.nextInt());

    double sal = calculateSalary();
    setSalary(sal);

    System.out.println("Your Salary Equals " + sal + "$");

     }
     public double calculateSalary() {
    if (job.equalsIgnoreCase("supervisor")) {
        if (hour <= 20) 
        {
            return hour * 20;
        }
        else {
            return (400 + (hour - 20) * 40);
        }
    }
    else if (job.equalsIgnoreCase("receptionist")) {
        if (hour <= 20){
            return hour * 10;
        }
        else {
            return (200 + (hour - 20) * 20);
        }
    }
    else if (job.equalsIgnoreCase("housekeeper")) {
        if (hour <= 20) {
            return hour * 5;
        }
        else {
            return(100 + (hour - 20) * 10);
        }
    }

    return 0;
}


    public void saveToDatabase() {
    String sql = "INSERT INTO Employee(name, phone, job, salary) VALUES(?,?,?,?)";

    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.setString(1, getName());
        pstmt.setString(2, getPhone());
        pstmt.setString(3, getJob());
        pstmt.setDouble(4, getSalary());

        pstmt.executeUpdate();
        System.out.println("Employee saved to database!");

    } catch (Exception e) {
        System.out.println("Error saving employee: " + e.getMessage());
    }
}


     }

   
