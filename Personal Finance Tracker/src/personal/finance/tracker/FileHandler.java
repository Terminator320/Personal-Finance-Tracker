/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package personal.finance.tracker;

import java.util.ArrayList;



/**
 *
 * @author 2480396
 */
public interface FileHandler {
    void saveToFile(String fileName, ArrayList<Transaction> tran);
    public ArrayList<Transaction> loadFromFile(String fileName);
    
    
}
