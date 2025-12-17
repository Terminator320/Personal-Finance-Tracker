/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal.finance.tracker;

import java.time.LocalDate;

/**
 *
 * @author 2480396
 */
public class Income extends Transaction{
    public Income() {
        super();
        this.category = "Income";
    }
    
    public Income (String description,double amount,LocalDate date) {
        super(description, amount, date);
        this.category = "Income";
    }

    @Override
    public String toString() {
        return "Income";
    }

    //Returns transaction details 
    @Override
    String getSummary() {
        return "Income\n" + super.toString();
    }


}
