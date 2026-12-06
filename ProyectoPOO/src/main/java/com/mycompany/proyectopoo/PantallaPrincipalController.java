
package com.mycompany.proyectopoo;

import Clases.EstadoEvento;
import Clases.Evento;
import Clases.GestionProveedores;
import Clases.CategoriaServicio;
import Clases.NombresArchivos;
import Clases.Proveedor;
import Clases.ServicioProveedor;
import Clases.TipoEvento;
import Clases.UnidadCobro;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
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

        if (eventos.isEmpty()) {
            cargarEventosIniciales();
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
        lblCantidadPrecioseventos.setText(String.format("Total de eventos : L. %.2f",totalDeEventos));
    }

     private void aplicarFiltro() {
        int indiceMes = cboMeses.getSelectionModel().getSelectedIndex(); //0 son todos 1 enero y asi

        EventosFiltrados.setPredicate(Evento -> {
            if (indiceMes <= 0) return true;
            return Evento.getFechaEvento().getMonthValue() == indiceMes;
        });
    }
     
    private void cargarEventosIniciales() {
        LocalDate hoy = LocalDate.now();

        Evento boda = new Evento(1, "Boda", "Javier",
                "9991-2345", TipoEvento.BODA, hoy.plusDays(20), 17, 0,
                6, "Jardín Los Olivos", 120);
        boda.agregarServicio(new ServicioProveedor("Banquete para invitados",
                CategoriaServicio.ALIMENTACION, 450.00, UnidadCobro.POR_INVITADO));

        Evento cumpleanos = new Evento(2, "Cumpleaños", "Daniela",
                "9876-5432", TipoEvento.CUMPLEANOS, hoy.plusDays(35), 15, 30,
                4, "Salón Las Palmas", 45);
        cumpleanos.agregarServicio(new ServicioProveedor("Decoración y montaje",
                CategoriaServicio.DECORACION, 6500.00, UnidadCobro.POR_EVENTO));

        Evento graduacion = new Evento(3, "Graduación  2027", "Carlos",
                "9988-7766", TipoEvento.GRADUACION, hoy.plusDays(50), 18, 0,
                5, "Centro de Convenciones", 180);
        graduacion.agregarServicio(new ServicioProveedor("Sonido e iluminación",
                CategoriaServicio.SONIDO_LUCES, 1800.00, UnidadCobro.POR_HORA));

        Evento corporativo = new Evento(4, "Aniversario", "Fernanda",
                "2234-5678", TipoEvento.CORPORATIVO, hoy.plusDays(70), 19, 0,
                4, "Hotel Plaza", 90);
        corporativo.agregarServicio(new ServicioProveedor("Fotografía del evento",
                CategoriaServicio.FOTOGRAFIA, 2200.00, UnidadCobro.POR_EVENTO));

        eventos.addAll(boda, cumpleanos, graduacion, corporativo);
        guardarEventosIniciales();
    }

    private void guardarEventosIniciales() {
        try (ObjectOutputStream flujoSalida = new ObjectOutputStream(
                new FileOutputStream(NombresArchivos.ARCHIVO_EVENTOS.getTexto()))) {
            for (Evento evento : eventos) {
                flujoSalida.writeObject(evento);
            }
        } catch (IOException e) {
            e.getMessage();
        }
    }
    
}
