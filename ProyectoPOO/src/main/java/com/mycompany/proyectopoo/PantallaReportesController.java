/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.proyectopoo;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableView;

/**
 * FXML Controller class
 *
 * @author Javier Eduardo
 */
public class PantallaReportesController implements Initializable {

    //Componenetes
    
    @FXML
    private DatePicker dpFechaInicial;
    
    @FXML
    private DatePicker dpFechaFinal;
    
    @FXML
    private TableView tbTablaFechas;
    
    @FXML
    private TableView tbTablaEventos;
     
    @FXML
    private Button btConsultarPorFecha;
    
    @FXML
    private Button btConsultarPorTipo;
    
    @FXML
    private Label resultadosFecha;
    
    @FXML
    private Label resultadosTipo;
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }    
    
    
    
    //Comportamientos
    @FXML
    public void ConsultarPorTipo(){
        
    }
    
    @FXML
    public void ConsultarPorFecha(){
        
    }
}
