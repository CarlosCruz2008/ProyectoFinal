
package com.mycompany.proyectopoo;

import Clases.EstadoEvento;
import Clases.Evento;
import Clases.NombresArchivos;
import Clases.TipoEvento;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.collections.*;
import java.time.Month;
import javafx.scene.control.cell.PropertyValueFactory;


public class PantallaPrincipalController implements Initializable {
    
    public static ObservableList<Evento> eventos;
    public static Evento eventoSeleccionado;
    
    @FXML
    private Button btnAgregarEvento;
    
    @FXML
    private Button btnverEventoSeleccionado;
    
    @FXML
    private ComboBox<Month> cboMeses;

    @FXML
    private TableColumn<Evento, Double> clmCostoFinal;

    @FXML
    private TableColumn<Evento, LocalDate> clmFechaEvento;

    @FXML
    private TableColumn<Evento, String> clmLugarEvento;

    @FXML
    private TableColumn<Evento, String> clmNombreEvento;

    @FXML
    private TableColumn<Evento, TipoEvento> clmTipoEvento;

    @FXML
    private TableColumn<Evento, Integer> clmcantidadInvitados;
    
    @FXML
    private TableColumn<EstadoEvento, String> clmEstado;

    @FXML
    private Label lblCantidadPrecioseventos;
    
    @FXML
    private TableView<Evento> tblEventosMostrados;


    @Override
    public void initialize(URL url, ResourceBundle rb) {
        eventos = FXCollections.observableArrayList();
        cboMeses.setItems(FXCollections.observableArrayList(Month.values()));
        cboMeses.setValue(LocalDate.now().getMonth());
        
        

        try(ObjectInputStream flujoEntrada = new ObjectInputStream(new FileInputStream(NombresArchivos.ARCHIVO_EVENTOS.getTexto()))){
           while(true){
               eventos.add((Evento)flujoEntrada.readObject());
           }
       }catch(IOException e){
           e.getMessage();
       } catch (ClassNotFoundException ex) {
           System.getLogger(PantallaPrincipalController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
       }
        
        tblEventosMostrados.setItems(eventos);
        clmNombreEvento.setCellValueFactory(new PropertyValueFactory<>("nombreEvento"));
        clmFechaEvento.setCellValueFactory(new PropertyValueFactory<>("fechaEvento"));
        clmTipoEvento.setCellValueFactory(new PropertyValueFactory<>("tipoEvento"));
        clmLugarEvento.setCellValueFactory(new PropertyValueFactory<>("lugarEvento"));
        clmcantidadInvitados.setCellValueFactory(new PropertyValueFactory<>("cantidadInvitados"));
        clmEstado.setCellValueFactory(new PropertyValueFactory<>("estadoEvento"));
        clmCostoFinal.setCellValueFactory(new PropertyValueFactory<>("costoTotal"));
        
        btnverEventoSeleccionado.disableProperty().bind(tblEventosMostrados.getSelectionModel().selectedItemProperty().isNull());
    }    
    
    @FXML
    private void cambiarEdicion() throws IOException {
        eventoSeleccionado = tblEventosMostrados.getSelectionModel().getSelectedItem();
        App.setRoot("PantallaEdicionEvento");
    }
    
    @FXML
    private void AgregarEvento() throws IOException {
        App.setRoot("PantallaEdicionEvento");
    }

}
