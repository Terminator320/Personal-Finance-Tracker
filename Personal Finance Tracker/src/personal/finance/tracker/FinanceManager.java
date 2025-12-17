/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal.finance.tracker;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author 2480396
 */
// -------------------------------------------------------  
// Final Project 
// Written by: George Vogas Id:2480396
// For “Programming 2” Section 1 – Winter 2025 
// --------------------------------------------------------  
public class FinanceManager implements FileHandler{
    private ArrayList<Transaction> transactionsList;

    public FinanceManager() {
        this.transactionsList = new ArrayList<Transaction>();
    }
    
    public ArrayList<Transaction> getTransactionsList() {
        return this.transactionsList;
    }

  
    public void addTransaction(Transaction t) {
        try {
            if(t == null) {
                throw new TransactionNotFoundException();
            }
            
            System.out.println("-----------------------");
            transactionsList.add(t);
            System.out.println("Transaction added\n" + t.getSummary());
        }
        catch(TransactionNotFoundException e) {
            System.out.println(e.getMessage());
        }
        
    }
    
    //loop throught all description in the transaction list and if the description macth revome it from the array
    public boolean removeTransaction(String description) {
        try {
            //used the searchTransactionByDescription method to find the transcation. Just how i used it in the menu() 
            Transaction t = searchTransactionByDescription(description, 0, transactionsList.size()-1);
            
            if(t != null) {
                transactionsList.remove(t);
                System.out.println("Transcation has been removed.");
                return true; 
            }
            else {
                throw new TransactionNotFoundException();
            }
        }
        catch(TransactionNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }
    
    
    public Transaction searchTransactionByDescription(String desc,int index, int end) { // implemented using recursion 
        //base case
        if(index > end) {
            return null;
        }
        
        //if its a match
        if(transactionsList.get(index).getDescription().equalsIgnoreCase(desc)) {
            return transactionsList.get(index);
        }
        
        return searchTransactionByDescription(desc, index+1, end);
    }
    
    
    public void displayAllTransactions() {
        try {
            if(transactionsList.isEmpty()) {
                throw new TransactionNotFoundException();
            }
            
            System.out.println("=========== All Transactions===========");
            for (Transaction transaction : transactionsList) {
                System.out.println(transaction.getSummary());
                System.out.println("-------------------------------------");
            }
        } catch(TransactionNotFoundException e) {
            System.out.println("There are no  transaction at the momment.");
        }   
    }
    
    //loops through all the transacation and gets the amount with the getting of transacation
    public double getTotalIncome() {
        double incomeAmount = 0.0;
            for (Transaction transaction : transactionsList) {
                if(transaction instanceof Income) {
                    incomeAmount += transaction.getAmount();
                }           
            }

        return incomeAmount;
    }
    
    //loops through all the transacation and gets the amount with the getting of transacation
    public double getTotalExpense(){
        double expenseTotal = 0.0;
            for (Transaction transaction : transactionsList) {
               if(transaction instanceof Expense) {
                   expenseTotal += transaction.getAmount();
               } 
           }
        return expenseTotal;
    }
    
   
    public double getTotalBalance() {
        return getTotalIncome() - getTotalExpense();
    }
    

    public void setSpendLimitCat(String cat, double limit) {
        boolean done = false;
        for (Transaction transaction : transactionsList) {
            if(transaction instanceof Expense ex) {
                if(ex.getCategory().equalsIgnoreCase(cat)) { 
                        ex.setSpendingLimit(limit);
                        done = true;
                } 
            } 
        }
            
        if(done) {
            System.out.println("Spending limit of $" + limit + " has been set for category " + cat);
        }
        else {
            System.out.println("There are no expenses found for category " + cat);
        }
    }

    public void calTotals() {
        Scanner sc = new Scanner(System.in);
        boolean done = false;
        String input;
        
        while(!done) {
            try {
                System.out.println("Enter Income, Expense or Balance to calculate: ");
                input = sc.next();
                
                if(input.equalsIgnoreCase("Income")) {
                    double incomeTotal = getTotalIncome();
                   System.out.println("Total income amount: $" +incomeTotal);
                   done = true;
                }
                else if(input.equalsIgnoreCase("Expense")) {
                    double expenseTotal = getTotalExpense();
                    System.out.println("Total expense amount: $"+expenseTotal);
                    done = true;
                }
                else if(input.equalsIgnoreCase("Balance")) {
                    double balance = getTotalBalance();
                    System.out.println("Total Balance: $" + balance);
                    done = true;
                }
                else {
                    System.out.println("Invaild answer. Please enter:\n- Income\n- Expense\n- Balance");
                    System.out.println("------------------------------------------------");
                }
            } catch(Exception e) {
                System.out.println("Invaild answer. Please try again.");
                System.out.println("------------------------------------------------");
            }
        } 
    }
    
    

    @Override
    public void saveToFile(String fileName, ArrayList<Transaction> tran) {
        try
        {
            ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(fileName)); //connecting to the file
            System.out.println("Saving to file....");
            outputStream.writeObject(tran); //writing the transcation object into the file 
            System.out.println("Transaction save to " + fileName);
            outputStream.close();
        }
        catch(IOException e)
        {
            System.out.println("Error trying to save to " + fileName);
        }
    }

    

    @Override
    public ArrayList<Transaction> loadFromFile(String fileName) {
        try
        {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName)); //conneting to file
            Object obj = ois.readObject(); //reading the transcation object from the file 
            ois.close();
            return (ArrayList<Transaction>) obj; //return the arraylist of transcations
        }
        catch(IOException e) 
        {
            System.out.println("Transaction not found." );
        }
        catch(ClassNotFoundException e) 
        {
            System.out.println("File not found.");
        }
        return  null;
    }
}