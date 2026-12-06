
package com.mycompany.proyectopoo;

import Clases.EstadoEvento;
import Clases.Evento;
import Clases.GestionProveedores;
import Clases.NombresArchivos;
import Clases.Proveedor;
import Clases.TipoEvento;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.collections.*;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.Locale;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.scene.control.cell.PropertyValueFactory;


public class PantallaPrincipalController implements Initializable {
    
    public static ObservableList<Evento> eventos;
    public static ObservableList<Proveedor> proveedores;
    public static Evento eventoSeleccionado;
    private FilteredList<Evento> EventosFiltrados;
    private SortedList<Evento> EventosOrdenados;
    
    // Controles de filtros y acciones
    @FXML private ComboBox<String> cboMeses;
    @FXML private Button btnAgregarEvento;
    @FXML private Button btnverEventoSeleccionado;
    @FXML private Button btnProveedores;
    @FXML private Button btnReportes;

    // Tabla de eventos
    @FXML private TableView<Evento> tblEventosMostrados;
    @FXML private TableColumn<Evento, Integer> clmNumeroEvento;
    @FXML private TableColumn<Evento, String> clmNombreEvento;
    @FXML private TableColumn<Evento, LocalDate> clmFechaEvento;
    @FXML private TableColumn<Evento, TipoEvento> clmTipoEvento;
    @FXML private TableColumn<Evento, String> clmLugarEvento;
    @FXML private TableColumn<Evento, Integer> clmcantidadInvitados;
    @FXML private TableColumn<Evento, EstadoEvento> clmEstado;
    @FXML private TableColumn<Evento, String> clmCostoFinal;
    @FXML private Label lblCantidadPrecioseventos;
    

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        eventos = FXCollections.observableArrayList();
        proveedores = FXCollections.observableArrayList();
        
        //carga de todos los meses en el combobox y seleccion de la opcion "todos"
        ObservableList<String> meses = FXCollections.observableArrayList("Todos");
        for (Month m : Month.values()) {
                String nombre = m.getDisplayName(TextStyle.FULL, new Locale("es", "ES"));
                meses.add(nombre.substring(0, 1).toUpperCase() + nombre.substring(1));
        }
        cboMeses.setItems(meses);
        cboMeses.getSelectionModel().selectFirst();
        
        // Carga el gestor con el mismo formato usado para guardar proveedores.
        GestionProveedores gestionProveedores = GestionProveedores.cargarDesdeArchivo();
        proveedores.setAll(gestionProveedores.getListaProveedores());
        
        //Carga del archivo eventos
        try(ObjectInputStream flujoEntrada = new ObjectInputStream(new FileInputStream(NombresArchivos.ARCHIVO_EVENTOS.getTexto()))){
           while(true){
               eventos.add((Evento)flujoEntrada.readObject());
           }
        }catch(IOException e){
            e.getMessage();
        } catch (ClassNotFoundException ex) {
            System.getLogger(PantallaPrincipalController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        
        clmNumeroEvento.setCellValueFactory(new PropertyValueFactory<>("indice"));
        clmNombreEvento.setCellValueFactory(new PropertyValueFactory<>("nombreEvento"));
        clmFechaEvento.setCellValueFactory(new PropertyValueFactory<>("fechaEvento"));
        clmTipoEvento.setCellValueFactory(new PropertyValueFactory<>("tipoEvento"));
        clmLugarEvento.setCellValueFactory(new PropertyValueFactory<>("lugarEvento"));
        clmcantidadInvitados.setCellValueFactory(new PropertyValueFactory<>("cantidadInvitados"));
        clmEstado.setCellValueFactory(new PropertyValueFactory<>("estadoEvento"));
        clmCostoFinal.setCellValueFactory(new PropertyValueFactory<>("CostoTotalFormato"));
        
        btnverEventoSeleccionado.disableProperty().bind(tblEventosMostrados.getSelectionModel().selectedItemProperty().isNull());
        
        //cada vez que se actualiza la lista se actualiza la label del costo total.
        cargarCostoTotalDeEventos();
        eventos.addListener((ListChangeListener<Evento>)change->{
            cargarCostoTotalDeEventos();
        });
        
        //inicializacion de arrays para que se pueda buscar dentro de ellas
        EventosFiltrados = new FilteredList<>(eventos, r -> true);
        EventosOrdenados = new SortedList<> (EventosFiltrados); 
        EventosOrdenados.comparatorProperty().bind(tblEventosMostrados.comparatorProperty());
        tblEventosMostrados.setItems(EventosOrdenados);
        
        //listener que activa el metodo de filtrar metodos cada vez que se cambia el valor del cbomeses
        cboMeses.valueProperty().addListener((obs, viejo, nuevo) -> aplicarFiltro());
    }    
    
    //cambio a pestaña de edicion
    @FXML
    private void cambiarEdicion() throws IOException {
        eventoSeleccionado = tblEventosMostrados.getSelectionModel().getSelectedItem();
        App.AbrirVentanaEncima("PantallaEdicionEvento");
    }
    
    //cambio a pestaña de agregar evento
    @FXML
    private void AgregarEvento() throws IOException {
        App.AbrirVentanaEncima("PantallaEdicionEvento");
    }
    
    //abrir ventana proveedores
    @FXML
    private void ventanaProveedores() throws IOException {
        App.AbrirVentanaEncima("PantallaProveedores");
    }

    //Consultar los reportes
    @FXML
    public void solicitarReportes() throws IOException {
        App.AbrirVentanaEncima("PantallaReportes");
    }
    
    private void cargarCostoTotalDeEventos(){
        double totalDeEventos = 0;
        for (int i = 0;i<eventos.size();i++){
            if(eventos.get(i).getEstadoEvento() != EstadoEvento.CANCELADO){
            totalDeEventos += eventos.get(i).getCostoTotal();
            }
        }
        lblCantidadPrecioseventos.setText(String.format("Total de eventos : L.%.2f",totalDeEventos));
    }
    
     private void aplicarFiltro() {
        int indiceMes = cboMeses.getSelectionModel().getSelectedIndex(); //0 son todos 1 enero y asi

        EventosFiltrados.setPredicate(Evento -> {
            if (indiceMes <= 0) return true;
            return Evento.getFechaEvento().getMonthValue() == indiceMes;
        });
    }
}
