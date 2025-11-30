/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package salonartisanats;

import java.net.URL;
import java.sql.Date;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 *
 * @author Chaymae.ELHAMZAOUI
 */
public class FXMLDocumentController implements Initializable {
    
    @FXML
    private Label label;
    @FXML private TableView<Stand> Stand;
    @FXML private TableColumn<Stand, String> Clientcol;
    @FXML private TableColumn<Stand, String> Categoriecol;
    @FXML private TableColumn<Stand, Integer> Prixcol;
    
    @FXML
    private TextField Clientid;
    @FXML
    private TextField Prixid;
    @FXML private ComboBox<String> Categorieid;
    @FXML
    private void Ajouter() {
        Stand st = new Stand();
        st.setCategory(Categorieid.getSelectionModel().getSelectedItem());
        st.setClient(Clientid.getText());
        st.setPrix((int) Double.parseDouble(Prixid.getText()));
        StandService.addStand(st);
        Stand.getItems().add(st);
    }
    @FXML
    private void Fermer() {
        System.exit(0);
    }
    @FXML
    
    private void Vider() {
       Stand st = (Stand)Stand .getSelectionModel().getSelectedItem();
       
      
       StandService.deleteStand(st);
       Stand.getItems().remove(st);
  
       Stand.getItems().add(st);
    }
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        Categorieid.getItems().clear();
        Categorieid.getItems().addAll
        ("Catégorie1" ,
            "Catégorie2" ,
            "Catégorie3");
        Categorieid.setOnAction(event ->{
            String cat =Categorieid.getValue();
        
            switch (cat){
            
                case "Catégorie1":
                    Prixid.setText("15000");
                
                    break;
                
                
            
                case "Catégorie2" :
                
                    Prixid.setText("20000");
                
                    break;
            
                case "Catégorie3" :
                
                    Prixid.setText("40000");
                break;
                
        
            }
        })  ;  
      
        Clientcol.setCellValueFactory(new PropertyValueFactory<>("client"));
        Categoriecol.setCellValueFactory(new PropertyValueFactory<>("category"));
        Prixcol.setCellValueFactory(new PropertyValueFactory<>("prix"));
        

        List stands = StandService.getStands(); 
        Stand.getItems().clear();
        Stand.getItems().addAll(stands);
      
   
        // TODO
    }    
    
}
