/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oopproject;
import java.util.Scanner;

/**
 *
 * @author Ard Al Jood
 */
public class person {
    Scanner sc = new Scanner (System.in);
    private String name;
    private String phone;
    private String choice;

    public person() {
    }

    

    public person(String name, String phone, String choice) {
        this.name = name;
        this.phone = phone;
        this.choice=choice;
    }

    public void setChoice(String choice) {
        this.choice = choice.toLowerCase();
    }

    
   public void setSc(Scanner sc) {
        this.sc = sc;
    }
    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
     public String getChoice() {
    return choice.toLowerCase().trim();
}
    
    public Scanner getSc() {
        return sc;
    }
 
    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

  public void identity(){
            System.out.println("Are you Admin or Customer or Employee ");
            setChoice(sc.nextLine());
            System.out.println("Enter your Name");
            setName(sc.nextLine());
            System.out.println("Enter Your Phone Number ");
            setPhone(sc.nextLine());
        switch (getChoice()){
             case  "admin"  : {
             Admin ad = new Admin();
             ad.setName(getName());
        ad.setPhone(getPhone());
        ad.setPassword("0000");
        ad.saveToDatabase();
             ad.identity();
             ad.adminMenu();
             
        break;
            }
            case "customer" :{
             User us = new User();
             us.setName(getName());
             us.setPhone(getPhone());
             us.identity();
             us.saveToDatabase();
        break;
            }
            case "employee" :{
              Employee Em = new Employee();
               Em.setName(getName());
               Em.setPhone(getPhone());
               Em.identity();
               Em.saveToDatabase();
        break;
            }
            default:
               System.out.println("we can't determine your identity"); 
        }
        
        }

   
}
