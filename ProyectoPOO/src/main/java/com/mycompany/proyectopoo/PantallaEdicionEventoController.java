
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
    private Button btnGuardar;
    
    @FXML
    private Button btnEditar;
    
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
        spHora.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 0));
        spMinuto.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 59, 0));
        
        btnEditar.setDisable(true);
        
        Evento ev = PantallaPrincipalController.eventoSeleccionado;
        if (ev != null) {
        btnGuardar.setDisable(true);
        btnEditar.setDisable(false);
        txtNombreEvento.setText(ev.getNombreEvento());
        txtNombreCliente.setText(ev.getNombreCliente());
        txtContactoCliente.setText(ev.getContactoCliente());
        txtLugarEvento.setText(ev.getLugarEvento());
        cboTipoEvento.setValue(ev.getTipoEvento());
        dpFecha.setValue(ev.getFechaEvento());
        spDuracionHoras.getValueFactory().setValue(ev.getDuracionHorasEvento());
        spCantidadInvitados.getValueFactory().setValue(ev.getCantidadInvitados());
        }
    }    
    
    
    @FXML
    public void Guardar(){
    eventos.add(new Evento(txtNombreEvento.getText(),
            txtNombreCliente.getText(),
            txtContactoCliente.getText(),
            cboTipoEvento.getSelectionModel().getSelectedItem(),
            dpFecha.getValue(),
            Integer.parseInt(spHora.getValue().toString()),
            Integer.parseInt(spMinuto.getValue().toString()),
            Integer.parseInt(spDuracionHoras.getValue().toString()),
            txtLugarEvento.getText(),
            Integer.parseInt(spCantidadInvitados.getValue().toString())
            ));
    
        guardarArchivo();
        limpiar();
        btnGuardar.setDisable(true);
    }
    
    @FXML
    public void editar(){
        btnGuardar.setDisable(false);
        btnEditar.setDisable(true);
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
    private void cambiarPantallaPrincipal() throws IOException {
        App.setRoot("PantallaPrincipal");
    }
    
    @FXML
    public void limpiar(){

         txtContactoCliente.setText(null); 
         txtLugarEvento.setText(null);
         txtNombreCliente.setText(null);
         txtNombreEvento.setText(null); 
         dpFecha.setValue(null);
         cboTipoEvento.getSelectionModel().select(null);
         spCantidadInvitados.setValueFactory(null);
         spHora.setValueFactory(null);
         spMinuto.setValueFactory(null);
         spDuracionHoras.setValueFactory(null);
    }
}
