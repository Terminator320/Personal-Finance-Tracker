/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal.finance.tracker;

import java.time.LocalDate;
import java.util.Objects;


/**
 *
 * @author 2480396
 */
public class Expense extends Transaction{
    private Double spendingLimit; //wrapper class

    public Expense() {
        super();
        this.category = "Travel";
        this.spendingLimit = null;
    }

    public Expense (String description,double amount,LocalDate date, String category) {
        super(description, amount, date,category);
        this.spendingLimit = null;
    }

    public Double getSpendingLimit() {
        return this.spendingLimit;
    }

    public void setSpendingLimit(double spendingLimit) {
        this.spendingLimit = spendingLimit;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final Expense other = (Expense) obj;
        return Objects.equals(this.spendingLimit, other.spendingLimit);
    }

   
    @Override
    public String toString() {
        return "Expense";
    }
    
    //Returns transaction details 
    @Override
    String getSummary() {
        return "Expense\n" + super.toString() + " || Category: " + this.category;
    }
  
}
