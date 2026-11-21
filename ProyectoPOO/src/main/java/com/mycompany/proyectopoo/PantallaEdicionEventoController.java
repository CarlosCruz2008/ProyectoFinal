
package com.mycompany.proyectopoo;
import Clases.*;
import static com.mycompany.proyectopoo.PantallaPrincipalController.eventos;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;


public class PantallaEdicionEventoController implements Initializable {

    @FXML
    private Button btnCancelar;

    @FXML
    private Button btnConfirmar;

    @FXML
    private Button btnCotizar;

    @FXML
    private ComboBox<TipoEvento> cboTipoEvento;

    @FXML
    private DatePicker dpFecha;

    @FXML
    private Spinner<?> spCantidadInvitados;

    @FXML
    private Spinner<?> spDuracionHoras;

    @FXML
    private Spinner<?> spHora;

    @FXML
    private Spinner<?> spMinuto;

    @FXML
    private TextField txtContactoCliente;

    @FXML
    private TextField txtLugarEvento;

    @FXML
    private TextField txtNombreCliente;

    @FXML
    private TextField txtNombreEvento;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }    
    
    
    @FXML
    public void Guardar(){
    eventos.add(new Evento(txtNombreEvento.getText(),
            txtNombreCliente.getText(),
            txtContactoCliente.getText(),
            cboTipoEvento.getSelectionModel().getSelectedItem(),
            dpFecha.getValue(),
            Integer.parseInt(spDuracionHoras.getValue().toString()),
            txtLugarEvento.getText(),
            Integer.parseInt(spCantidadInvitados.getValue().toString())
            ));
    }
    
    @FXML
    public void editar(){
        
    }
    
    @FXML 
    public void confirmar(){
       
    }
    
    @FXML
    public void cotizar(){
        
    }
    
    @FXML
    public void cancelar(){
        
    }
    
}
