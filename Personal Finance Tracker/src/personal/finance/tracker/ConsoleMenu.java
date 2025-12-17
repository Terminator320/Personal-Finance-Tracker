/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal.finance.tracker;

import java.util.ArrayList;

/**
 *
 * @author GeorgeVogas
 */
// -------------------------------------------------------  
// Final Project 
// Written by: George Vogas Id:2480396
// For “Programming 2” Section 1 – Winter 2025 
// -------------------------------------------------------- 
public class ConsoleMenu {
/*
This class is for the consle output/menu. There are 9 option to pick from: 
    1. Add new transaction
    2. Search transaction by description
    3. Remove transaction by description
    4. Display all transactions
    5. Calculate Total Income / Expense / Balance
    6. Save transactions to file
    7. Load transactions from file 
    8. Set spending limit 
    9. Exit
    
This program takes the input of the user and does one of the option. It will run until the user input (9) then i will exit and display a closing message. 
    
*/    
    public void menu() {
        FinanceManager manager = new FinanceManager(); //calling the finance manger to be able to use all the methods from it
        int input;

                do {
                    input = UserInputManager.retrieveUserOption(); // to get user input of choise
                    
                    if(input == 1) { //1. Add New Transaction
                        Transaction newTran = UserInputManager.retrieveNewTransactionInfo(); // getting the type of transcation (income or expense)
                        manager.addTransaction(newTran); //adding to arrayList of transcation
                        printLine(); //printing a separator 
                    }
                    
                    
                    if(input == 2) { //2. Search Transaction by Description
                        String description = UserInputManager.retrieveDescription(); //retriving the description name 
                        Transaction t = manager.searchTransactionByDescription(description, 0, manager.getTransactionsList().size()-1); //using resersing to find the transaction
                        printLine(); //printing a separator 
                        
                        //checking if the transaction found based on the description is real or not
                        if(t != null) {
                            System.out.println("Transcation found:\n"+t.getSummary());  //print the deatils of the transaction
                        } 
                        else {
                            System.out.println("There is no transcation with the description: "+ description);
                        }
                        printLine(); //printing a separator 
                    }
                    
                    
                    if(input == 3) { //3. Remove Transaction by Description
                        String inputDesc = UserInputManager.retrieveDescription();  //retriving the description name 
                        manager.removeTransaction(inputDesc); //calls removeTransaction from Finance Manager and remove the transaction from the arraylist
                        printLine(); //printing a separator 
                    }
                    
                    
                    if(input == 4) { //4. Display All Transactions
                        manager.displayAllTransactions(); //calls displayAllTransactions from finance manager and prints all transactions
                        printLine(); //printing a separator 
                    }
                    
                    
                    if(input == 5) { //5. Calculate Total Income / Expense / Balance
                        manager.calTotals(); //calls calTotals from finance manager and calculate the totals base of what the user inputs (Income / Expense / Balance)
                        printLine(); //printing a separator 
                    }
                    
                    
                    if(input == 6) { //6. Save Transactions to File
                        String fileName = UserInputManager.retrieveFileName(); //retriving the file name
                        ArrayList<Transaction> transactionsList = manager.getTransactionsList(); //getting the transcation list
                        manager.saveToFile(fileName, transactionsList); //saving the transcation in the list to the file based on the file name
                        printLine(); //printing a separator 
                    }
                    
                    
                    if(input == 7) { //7. Load Transactions from File
                        String fileName = UserInputManager.retrieveFileName(); //retriving the file name
                        ArrayList<Transaction> trans = manager.loadFromFile(fileName);
                        if(trans != null) { //if the array is null it throws IOException from loadFromFile 
                            for (Transaction tran : trans) {
                               manager.addTransaction(tran); //adding to the list 
                            }
                        printLine(); //printing a separator 
                        } 
                    }

                    
                    if(input ==8) { //8. Set Spending Limit
                        String category = UserInputManager.retrieveCategory();
                        double limit = UserInputManager.retrieveSpendLimit();
                        manager.setSpendLimitCat(category, limit);
                        printLine(); //printing a separator 
                    }

                } while(input !=9);
                    System.out.println("Thank you!\nHope to see you again soon."); //closing message 
    }
    
    //method for printing a separator
    public static void printLine(){
         System.out.println("===================================================");
    }
}
