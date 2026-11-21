
package com.mycompany.proyectopoo;
import Clases.*;
import static Clases.NombresArchivos.*;
import static com.mycompany.proyectopoo.PantallaPrincipalController.eventos;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;


public class PantallaEdicionEventoController implements Initializable {

   private  ObservableList<TipoEvento> tiposEventos;
    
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
    private Spinner<Integer> spCantidadInvitados;

    @FXML
    private Spinner<Integer> spDuracionHoras;

    @FXML
    private Spinner<Integer> spHora;

    @FXML
    private Spinner<Integer> spMinuto;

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
        tiposEventos =  FXCollections.observableArrayList(TipoEvento.values());
        cboTipoEvento.setItems(tiposEventos);
        
               spCantidadInvitados.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 500, 0));
               spDuracionHoras.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 24, 0));
               spHora.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 24, 0));
               spMinuto.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 0));
               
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
    
        guardarArchivo();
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
    
    public void guardarArchivo(){
       try(ObjectOutputStream flujoSalida = new ObjectOutputStream(new FileOutputStream(ARCHIVO_EVENTOS.getTexto()))){
           for(int i = 0; i<eventos.size();i++){
               flujoSalida.writeObject(eventos.get(i));
           }
       }catch(IOException e){
           e.getMessage();
       }
   }
    @FXML
    private void cambiarPrincipal() throws IOException {
        App.setRoot("PantallaPrincipal");
    }
}
