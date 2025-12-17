/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personal.finance.tracker;

/**
 *
 * @author 2480396
 */
public class TransactionNotFoundException extends Exception{

    public TransactionNotFoundException() {
        super("Error. Transaction not found!");
    }

    public TransactionNotFoundException(String message) {
        super(message);
    }


}
