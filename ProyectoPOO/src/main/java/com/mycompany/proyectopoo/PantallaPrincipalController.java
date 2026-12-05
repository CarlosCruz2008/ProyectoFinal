
package com.mycompany.proyectopoo;

import Clases.CategoriaServicio;
import Clases.EstadoEvento;
import Clases.Evento;
import Clases.NombresArchivos;
import Clases.Proveedor;
import Clases.ServicioProveedor;
import Clases.TipoEvento;
import Clases.UnidadCobro;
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
    public static ObservableList<ServicioProveedor> servicios;
    public static Evento eventoSeleccionado;
    private FilteredList<Evento> EventosFiltrados;
    private SortedList<Evento> EventosOrdenados;
    
    @FXML
    private Button btnAgregarEvento;
    
    @FXML
    private Button btnProveedores;
    
    @FXML
    private Button btnverEventoSeleccionado;
    
    @FXML
    private ComboBox <String> cboMeses;
    
    @FXML
    private TableColumn<Evento, String> clmCostoFinal;

    @FXML
    private TableColumn<Evento, LocalDate> clmFechaEvento;

    @FXML
    private TableColumn<Evento, String> clmLugarEvento;
    
    @FXML
    private TableColumn <Evento, Integer> clmNumeroEvento;

    @FXML
    private TableColumn<Evento, String> clmNombreEvento;

    @FXML
    private TableColumn<Evento, TipoEvento> clmTipoEvento;

    @FXML
    private TableColumn<Evento, Integer> clmcantidadInvitados;
    
    @FXML
    private TableColumn<Evento, EstadoEvento> clmEstado;

    @FXML
    private Label lblCantidadPrecioseventos;
    
    @FXML
    private TableView<Evento> tblEventosMostrados;
    
    //Boton de reportes
    @FXML
    private Button btnReportes;
    

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        eventos = FXCollections.observableArrayList();
        proveedores = FXCollections.observableArrayList();
        servicios = FXCollections.observableArrayList();
        ObservableList<String> meses = FXCollections.observableArrayList("Todos");
        for (Month m : Month.values()) {
                String nombre = m.getDisplayName(TextStyle.FULL, new Locale("es", "ES"));
                meses.add(nombre.substring(0, 1).toUpperCase() + nombre.substring(1));
        }
        cboMeses.setItems(meses);
        cboMeses.getSelectionModel().selectFirst();
        
        //carga de los archivos servicio, eventos y proveedores
        try(ObjectInputStream flujoEntrada = new ObjectInputStream(new FileInputStream(NombresArchivos.ARCHIVO_PROVEEDORES.getTexto()))){
           while(true){
               proveedores.add((Proveedor)flujoEntrada.readObject());
           }
        }catch(IOException e){
            e.getMessage();
        } catch (ClassNotFoundException ex) {
            System.getLogger(PantallaPrincipalController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        ///hay que cargar todos los servicios aca.
        try(ObjectInputStream flujoEntrada = new ObjectInputStream(new FileInputStream(NombresArchivos.ARCHIVO_SERVICIOS.getTexto()))){
           while(true){
               servicios.add((ServicioProveedor)flujoEntrada.readObject());
           }
        }catch(IOException e){
            e.getMessage();
        } catch (ClassNotFoundException ex) {
            System.getLogger(PantallaPrincipalController.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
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
        
        //para buscar los eventos por mes
        EventosFiltrados = new FilteredList<>(eventos, r -> true);
        EventosOrdenados = new SortedList<> (EventosFiltrados); 
        EventosOrdenados.comparatorProperty().bind(tblEventosMostrados.comparatorProperty());
        tblEventosMostrados.setItems(EventosOrdenados);
        
        
        //solo prueba para verificar si carga bien
        servicios.add(new ServicioProveedor("comida",CategoriaServicio.ALIMENTACION,10,UnidadCobro.POR_INVITADO));
        
        cboMeses.valueProperty().addListener((obs, viejo, nuevo) -> aplicarFiltro());
    }    
    
    @FXML
    private void cambiarEdicion() throws IOException {
        eventoSeleccionado = tblEventosMostrados.getSelectionModel().getSelectedItem();
        App.AbrirVentanaEncima("PantallaEdicionEvento");
    }
    
    @FXML
    private void AgregarEvento() throws IOException {
        App.AbrirVentanaEncima("PantallaEdicionEvento");
    }
    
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
        int indiceMes = cboMeses.getSelectionModel().getSelectedIndex(); // 0 = Todos, 1 = Enero...

        EventosFiltrados.setPredicate(Evento -> {
            if (indiceMes <= 0) return true; // "Todos"
            return Evento.getFechaEvento().getMonthValue() == indiceMes;
        });
    }
}
