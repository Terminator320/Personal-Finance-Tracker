/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal.finance.tracker;


import java.io.Serializable;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

/**
 *
 * @author 2480396
 */
// -------------------------------------------------------  
// Final Project 
// Written by: George Vogas Id:2480396
// For “Programming 2” Section 1 – Winter 2025 
// -------------------------------------------------------- 
public abstract class Transaction implements Serializable{
    protected String description;
    protected  double amount;
    protected LocalDate date;
    protected String category;

    public Transaction() {
        this.amount = 300.0;
        this.description = "New car";
        this.date = LocalDate.now(); //mm-day-year
        this.category = "N/A";
    }

    public Transaction (String description,double amount,LocalDate date) {
        this.description = description;
        this.amount = amount;
        this.date = date;
    }

    public Transaction(String description, double amount, LocalDate date, String category) {
        this.description = description;
        this.amount = amount;
        this.date = date;
        this.category = category;
    }
    
    
    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getAmount() {
        return this.amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getDate() {
        return this.date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getCategory() {
        return this.category;
    }

    public void setCategory(String category) {
        this.category = category;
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
        final Transaction other = (Transaction) obj;
        if (Double.doubleToLongBits(this.amount) != Double.doubleToLongBits(other.amount)) {
            return false;
        }
        if (!Objects.equals(this.description, other.description)) {
            return false;
        }
        if (!Objects.equals(this.category, other.category)) {
            return false;
        }
        return Objects.equals(this.date, other.date);
    }
    
   
    @Override
    public String toString() {
        DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formatDate = this.date.format(format);
        return "Description: " + this.description + " || Date: " + formatDate + " || Amount: $" + this.amount;
    }

    
    abstract String getSummary(); //Returns transaction details 
}
