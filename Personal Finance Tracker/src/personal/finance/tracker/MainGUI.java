/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template


 */
package personal.finance.tracker;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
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
public class MainGUI extends Application{
    /** * @param args the command line arguments */ 
    
    public static void main(String[] args) { 
        launch(args); 
    }  
    
    @Override 
    public void start(Stage stage) throws Exception { 
        FXMLLoader fxmlLoader = new FXMLLoader(MainGUI.class.getResource("MainGUI.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Finance Tracker");
        stage.setScene(scene);
        stage.show(); 
    }

}
