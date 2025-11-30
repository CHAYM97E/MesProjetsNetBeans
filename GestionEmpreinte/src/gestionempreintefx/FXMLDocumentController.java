/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gestionempreintefx;

import gestionempreinte.Empreinte;
import gestionempreinte.EmprinteService;
import java.net.URL;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ComboBox;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

/**
 *
 * @author Chaymae.ELHAMZAOUI
 */
public class FXMLDocumentController implements Initializable {
    
    @FXML
    private Label label;
    
    
    @FXML private TableView<Empreinte> Empreinte;
    @FXML private TableColumn<Empreinte, String> livre;
    @FXML private TableColumn<Empreinte, String> Empreinteur ;
    @FXML private TableColumn<Empreinte, Date> DateEmpreinte;
    @FXML private TableColumn<Empreinte, Date> DateRetour;

    @FXML private TextField Emprinteur;
    @FXML private ComboBox<String> Livre;
    @FXML private CheckBox enretard;

    @FXML
    private void EnRetard() {
        if (enretard.isSelected()) {
            // Charger uniquement les emprunts en retard
            List retards = EmprinteService.getEmpruntsRetard(7); // ex : +7 jours de retard
            Empreinte.getItems().clear();
            Empreinte.getItems().addAll(retards);
        } else {
            List emprunts = EmprinteService.getEmpreintes(); // ex : +7 jours de retard
            Empreinte.getItems().clear();
            Empreinte.getItems().addAll(emprunts);
        }
    }

    
    @FXML
    private void Quitter() {
        System.exit(0);
    }

    @FXML
    private void Retourner() {
       Empreinte ep = (Empreinte)Empreinte .getSelectionModel().getSelectedItem();
       int indexep = Empreinte.getSelectionModel().getSelectedIndex();
       ep.setDateRetour(new java.util.Date());
       EmprinteService.updateEmprunt(ep);
       Empreinte.getItems().set(indexep, ep); 
    }

    @FXML
    private void Creer() {
        Empreinte ep = new Empreinte();
        ep.setLivre(Livre.getSelectionModel().getSelectedItem());
        ep.setEmpreinteur(Emprinteur.getText());
        ep.setDateEmpreinte(new java.util.Date());
        EmprinteService.addEmprunt(ep);
        Empreinte.getItems().add(ep);
    }
    @Override
    
    public void initialize(URL location, ResourceBundle resources) {
        Livre.getItems().clear();
        Livre.getItems().addAll
        ("Clean Code" ,
            "Design Patterns" ,
            "Effective Java" ,
            "Java: The Complete Reference");
      
        List emprunts = EmprinteService.getEmpreintes(); 
        livre.setCellValueFactory(new PropertyValueFactory<>("livre"));
        Empreinteur.setCellValueFactory(new PropertyValueFactory<>("Empreinteur"));
        DateEmpreinte.setCellValueFactory(new PropertyValueFactory<>("DateEmpreinte"));
        DateRetour.setCellValueFactory(new PropertyValueFactory<>("DateRetour"));
        
        Empreinte.getItems().clear();
        Empreinte.getItems().addAll(emprunts);
      
   
        
         // TODO
    }    
    
}
