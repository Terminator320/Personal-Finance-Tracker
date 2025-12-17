/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal.finance.tracker;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;
/**
 *
 * @author GeorgeVogas
 */
// -------------------------------------------------------  
// Final Project 
// Written by: George Vogas Id:2480396
// For “Programming 2” Section 1 – Winter 2025 
// -------------------------------------------------------- 
public class UserInputManager {
    
    //the menu/welcome message for the user to pick there option
    public static int retrieveUserOption() {
        Scanner sc = new Scanner(System.in);
        int option = 0; 
        
        while(option < 1 || option >9) {
            System.out.printf("%-38s\n","----- Personal Finance Tracker -----");
            System.out.printf("%-38s\n"," 1. Add New Transaction ");
            System.out.printf("%-38s\n"," 2. Search Transaction by Description");
            System.out.printf("%-38s\n"," 3. Remove Transaction by Description");
            System.out.printf("%-38s\n"," 4. Display All Transactions");
            System.out.printf("%-38s\n"," 5. Calculate Total Income / Expense / Balance");
            System.out.printf("%-38s\n"," 6. Save Transactions to File");
            System.out.printf("%-38s\n"," 7. Load Transactions from File");
            System.out.printf("%-38s\n"," 8. Set Spending Limit");
            System.out.printf("%-38s\n"," 9. Exit ");
            System.out.printf("%-38s\n","Enter your choice: ");

            String input = sc.next();

            try {
                option = Integer.parseInt(input);
                if(option < 1 || option > 9 ) {
                    System.out.println("Choose a number between 1 and 9.");
                }
            } 
            catch(NumberFormatException e) {
                System.out.println("Invaild input. Enter a number between 1 and 9.");
            }
        }

        return option;
    }
    
    
    //for add new transaction
    //getting new Transaction info and return the Transaction object 
    public static Transaction retrieveNewTransactionInfo() {
        Scanner sc = new Scanner(System.in);
        Transaction transaction = null;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String input;
        
        while(transaction == null) {
            try {
                System.out.println("Is this transaction an expense or income: ");
                input = sc.next();

                sc.nextLine();
                
                if(input.equalsIgnoreCase("income")) {
                    System.out.println("Enter description: ");
                    String desc = sc.nextLine();

                    System.out.println("Enter date in the format (YYYY-MM-DD): ");
                    String dateIN = sc.nextLine();
                    LocalDate date = LocalDate.parse(dateIN , formatter);
                    
                    double amount = retrieveVaildAmount();

                    transaction = new Income(desc,amount ,date );
                } 
                else if(input.equalsIgnoreCase("expense")) {
                    System.out.print("Enter description: ");
                    String desc = sc.nextLine();

                   System.out.println("Enter date in the format (YYYY-MM-DD): ");
                    String dateIN = sc.nextLine();
                    LocalDate date = LocalDate.parse(dateIN, formatter);
                    
                    double amount = retrieveVaildAmount();

                    System.out.print("Enter catergory: ");
                    String catergory = sc.nextLine();

                    transaction = new Expense(desc , amount, date, catergory);
                } else {
                    System.out.println("Invalid choice. Please enter (income or expense):");
                    System.out.println("-----------------------------");
                }
            }
            catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use (YYYY-MM-DD).");
                System.out.println("--------------------------------");
            }  
            catch(Exception e) {
                System.out.println("Error. Try again.");
                System.out.println("--------------------------------");
            }
        }      
        return transaction;
    }

    //for reading the amount with rebostness 
    public static double retrieveVaildAmount() {
        Scanner sc =new Scanner(System.in);
        double amount = 0.0;
        boolean done = false;
        
        while(!done) {
            System.out.print("Enter amount $: ");
            String input = sc.next();
            
            try {
                amount = Double.parseDouble(input);
                if(amount < 0) {
                    System.out.println("Amount must be postive.");
                }
                else {
                    done = true;
                }
            }
            catch(NumberFormatException e) {
                System.out.println("Enter a vaild number.");
            }
        }
        return amount;
    }
    
    public static String retrieveDescription(){
        Scanner sc = new Scanner(System.in);    
        System.out.print("What is the description of the transcation: ");
        String desc = sc.nextLine();
        
        return desc;
    }
    

    public static double retrieveSpendLimit() {
        Scanner sc = new Scanner(System.in);
        double ammount=0.0;
        boolean done = false;
        
        while(!done) {
            System.out.println("Enter a spending limit: ");
            String inout = sc.next();
            try { 
                ammount = Double.parseDouble(inout);
                if(ammount < 0) {
                     System.out.println("Amount must be postive.");
                 }
                 else {
                     done = true;
                 }
            }
            catch(NumberFormatException e) {
                System.out.println("Enter a vaild number.");
            }
        }
        return ammount;
    }
    
 
    public static String retrieveCategory() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the expense category that you would like to set a spending limit: ");
        String cat = sc.nextLine();
        
        return cat;
    }
    
    
    public static String retrieveFileName() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the file name: ");
        String fileName = sc.next();
        
        return fileName;
    }

}
