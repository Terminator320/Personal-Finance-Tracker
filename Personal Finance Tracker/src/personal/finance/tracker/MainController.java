/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package personal.finance.tracker;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.format.DateTimeFormatter;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

/**
 *
 * @author GeorgeVogas
 */
// -------------------------------------------------------  
// Final Project 
// Written by: George Vogas Id:2480396
// For “Programming 2” Section 1 – Winter 2025 
// -------------------------------------------------------- 

public class MainController {
    @FXML
    private TextField descTextField;
    @FXML
    private TextField amountTextField;
    @FXML
    private TextField dateTextField;
    @FXML
    private TextField categoryFeild;
    @FXML
    private TextField spendField;
    @FXML
    private ComboBox<String> typeBox;
    @FXML
    private ComboBox<String> categoryBox;
    @FXML
    private TableView<Transaction> transactionListView;
    @FXML
    private TableColumn<Transaction , String> descriptionCol;
    @FXML
    private TableColumn<Transaction , Double> amountCol;
    @FXML
    private TableColumn<Transaction , String> dateCol;
    @FXML
    private TableColumn<Transaction, String> categoryCol;
    @FXML
    private PieChart pieChart;
    private final ObservableList<Transaction> transactions = FXCollections.observableArrayList();
    private final DateTimeFormatter format = DateTimeFormatter.ofPattern("yyyy MM dd");

    

   @FXML
    public void initialize() {
        // Set ComboBox options
        typeBox.getItems().addAll("Income", "Expense");
        categoryBox.getItems().addAll("Food", "Entertainment", "Utilities", "Transport");

        // Initialize table columns
        descriptionCol.setCellValueFactory(new PropertyValueFactory<>("description"));
        amountCol.setCellValueFactory(new PropertyValueFactory<>("amount"));
        dateCol.setCellValueFactory(new PropertyValueFactory<>("date"));
        categoryCol.setCellValueFactory(new PropertyValueFactory<>("category"));

        updatePieChart(); //pie chart
    }
   
    
    @FXML
    public void addTranscation() {
        try {
            String description = descTextField.getText();
            double amount = Double.parseDouble(amountTextField.getText());
            String dateField = dateTextField.getText();
            String type = typeBox.getValue();
            String category = categoryBox.getValue();
            
            Transaction newTransaction = createTrans(type, description, amount, dateField, category); //using helping methoded
            
            if(newTransaction != null) { //just for expense and checking if the spending limit is exceeded
                if(newTransaction instanceof Expense ex) { //check if the transcation is an expense 
                    double totalAmount = findTotalAmount(ex.getCategory())+ex.getAmount();
                    Double limit = findSpendingLimit(ex.getCategory());

                    //checking if the limit is sent and that the amount it bigger then the limit
                    if(limit != null && totalAmount > limit) {
                        showWarning("The spending limit for " + ex.getCategory() + " has been exceeded. The limit is $" + limit);
                        showError("Can not add transcation to list. Please re enter a new transcation that is whithin your spending limit: $" + limit);
                        
                        descTextField.clear();
                        amountTextField.clear();
                        dateTextField.clear();
                        typeBox.setValue(null);
                        categoryBox.setValue(null);
                        return;
                    }
                }

                //updating the table and the pie chart and adding the transcation to the array
                transactions.add(newTransaction);
                transactionListView.setItems(transactions);
                updatePieChart();
                
                descTextField.clear();
                amountTextField.clear();
                dateTextField.clear();
                typeBox.setValue(null);
                categoryBox.setValue(null);                   
            } 
            else {
                showError("Failed to create trasnsaction. Please try again.");
            }          
        }
        catch(NumberFormatException e ){
            showError("Invaild number entered.");
        }
    }
    
    
    @FXML
    public void searchByDescription() {
        Transaction t = searchTransactionByDescription();
        
        if(t != null) {
            showSuccess("Transcation found: " + t.getSummary());
            descTextField.clear();
        }
        else {
            showError("Transcation not found with that description.");
            descTextField.clear();
        }
    }

    
    @FXML
    public void deleteTrans() {
        Transaction t = transactionListView.getSelectionModel().getSelectedItem();
         if (t != null) {
            transactions.remove(t); //its bounded to the other one
            
            updatePieChart();
        } 
        else {
            showError("No transaction selected to delete.");
        }
    }
    
    
    @FXML
    public void setSpend() {
        try {
            double spendLimit = Double.parseDouble(spendField.getText());
            String category = categoryFeild.getText();

            if(category != null && !category.isEmpty()) {
                for(Transaction trans: transactionListView.getItems()) {
                    if (trans instanceof Expense ex) {
                        if(ex.getCategory().equalsIgnoreCase(category)) {
                            ex.setSpendingLimit(spendLimit);
                        }
                    } 
                } 
                showSuccess("Spending limit set for " + category);
                spendField.clear();
                categoryFeild.clear();
            }
            else {
                showError("Enter vaild category name.");
                spendField.clear();
                categoryFeild.clear();
            }
        }
        catch(NumberFormatException e) {
            showError("Invalid number. Enter a positive number for spending limit.");  
        }
    }
    
    
    @FXML
    public void saveTransToFile() {
        Stage stage = (Stage) descTextField.getScene().getWindow();
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Saving Transcation");
        
         FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Text File" ,"*.txt");
         fileChooser.getExtensionFilters().add(extFilter);
         File selectedFile = fileChooser.showSaveDialog(stage);
        
        if(selectedFile != null) {
            try {
                ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(selectedFile));
                ArrayList<Transaction> transactionsToSave = new ArrayList<>(transactions);
                outputStream.writeObject(transactionsToSave);
                outputStream.close();
                showSuccess("All transcation saved to " + fileChooser.getTitle());
            }
            catch(IOException e) {
                showError("Failed to save transcations: " + e.getMessage());
            }
        }
    }
    
    
    @FXML
    public void loadTransFromFile() {
        Stage stage = (Stage) descTextField.getScene().getWindow();
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Load Transcation");
        
         FileChooser.ExtensionFilter extFilter = new FileChooser.ExtensionFilter("Text File (*.txt)" ,"*.txt");
         fileChooser.getExtensionFilters().add(extFilter);
         File selectedFile = fileChooser.showOpenDialog(stage);
        
        if(selectedFile != null) {
            try {
                ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(selectedFile));
                ArrayList<Transaction> transactionsToLoad =  (ArrayList<Transaction>) inputStream.readObject();
                
                transactions.addAll(transactionsToLoad);
                transactionListView.setItems(transactions);
                updatePieChart();
                inputStream.close();
                showSuccess("All transcation loaded from " + fileChooser.getTitle());
            }
            catch(IOException e) {
                showError("Failed to load transcations: " + e.getMessage());
            } catch (ClassNotFoundException e) {
                showError("Failed to find file: " + e.getMessage());
            }
        }
    }

    
    private double findTotalAmount(String cate){
        double total = 0;
        for(Transaction tran: transactionListView.getItems()) {
            if(tran instanceof Expense t) {
                if(t.getCategory().equals(cate)) {
                    total += t.getAmount();
                }
            }
        }
        return total;
    }
    
    
    private Double findSpendingLimit(String cate) {
        for (Transaction tran : transactionListView.getItems()) {
            if (tran instanceof Expense ex) {
                if(ex.getCategory().equalsIgnoreCase(cate) && ex.getSpendingLimit() != null) {
                    return ex.getSpendingLimit();
                }
            }
        }
        return null;
    }
    
    
    private Transaction createTrans(String type, String description, double amount, String dateField, String category) {
        try {
            LocalDate date = LocalDate.parse(dateField, format);
            if (date.getYear() < 1800 || date.getYear() > 3000) {
                throw new DateTimeParseException("Year not in range (1800-3000)", dateField, 0);
            }
            
            
            switch (type) {
                case "Income":
                    return new Income(description, amount, date);
                case "Expense":
                    Expense e = new Expense(description, amount, date, category);
                    //if there is a spending limit set already, set that new transcation spending limit to it 
                    for (Transaction tran : transactionListView.getItems()) {
                        if (tran instanceof Expense ex) {
                            if(ex.getCategory().equalsIgnoreCase(category) && ex.getSpendingLimit() != null) {
                                e.setSpendingLimit(ex.getSpendingLimit());
                                break;
                            }
                        }
                    }
                    return e;
                default:
                    throw new TransactionNotFoundException();
            }
        }
        catch(TransactionNotFoundException e) {
            showError("Invalid number format for amount. Please enter a valid number.");
        } 
        catch (DateTimeParseException e) {
            showError("Invalid date format. Please use yyyy MM dd, and year must be between 1800 and 3000.");
        }
        catch (Exception e) {
            showError("Something went wrong. Please check your input." + e.getMessage());
        }
        return null;
    }
    
    
    private Transaction searchTransactionByDescription() {
        try {
            String desc = descTextField.getText();
            if(desc != null & !desc.isEmpty()) {
                for (Transaction trans : transactionListView.getItems()) {
                    if(trans.getDescription().equalsIgnoreCase(desc)) {
                        return trans;
                    }
                }   
            } 
            else {
                throw new TransactionNotFoundException();
            }
        }
        catch(TransactionNotFoundException e) {
            showError(e.getMessage());
        }
         return null;
    }
    
    
    private void updatePieChart() {
        double totalFood = 0;
        double totalUtilities = 0;
        double totalEntertainment = 0;
        double totalTransport = 0;

        for (Transaction transaction : transactionListView.getItems()) {
            if (transaction instanceof Expense ex) {
                switch (ex.getCategory()) {
                    case "Food":
                        totalFood += ex.getAmount();
                        break;
                    case "Utilities":
                        totalUtilities += ex.getAmount();
                        break;
                    case "Entertainment":
                        totalEntertainment += ex.getAmount();
                        break;
                    case "Transport":
                        totalTransport += ex.getAmount();
                        break;
                    default: 
                }
            }
        }
        
        pieChart.getData().clear(); //to reset the pie chart
        
        double total = totalFood + totalUtilities + totalEntertainment + totalTransport;
        
        if (total == 0) {
            pieChart.setTitle("No expense data to display.");
            return; // Don't add anything
        } 
        
        if (totalFood > 0) {
            pieChart.getData().add(new PieChart.Data("Food", totalFood));
        }
        if (totalUtilities > 0) {
            pieChart.getData().add(new PieChart.Data("Utilities", totalUtilities));
        }
       if (totalEntertainment > 0) {
            pieChart.getData().add(new PieChart.Data("Entertainment", totalEntertainment));
        }
        if (totalTransport > 0) {
            pieChart.getData().add(new PieChart.Data("Transport", totalTransport));
        }
    }

    
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Input Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private void showSuccess(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
     private void showWarning(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Warning");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
