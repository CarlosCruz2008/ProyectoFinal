
package com.mycompany.proyectopoo;
import Clases.*;
import static Clases.NombresArchivos.*;
import static com.mycompany.proyectopoo.PantallaPrincipalController.eventos;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ResourceBundle;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.FileChooser;
import javafx.stage.Stage;


public class PantallaEdicionEventoController implements Initializable {

    
    private ObservableList<TipoEvento> tiposEventos;// lista pra la combobox de los tipos, GRADUACION etc
    private ObservableList<ServicioProveedor> serviciosEvento; //si se selecciona un evento se cargarn los servicios del evento en esta lista
    int indiceEvento;//indice que se carga a partir de la cantidad de eventos guardados en el txt
    
    
    // Datos generales del evento
    @FXML private TextField txtNombreEvento;
    @FXML private TextField txtNombreCliente;
    @FXML private TextField txtContactoCliente;
    @FXML private TextField txtLugarEvento;
    @FXML private ComboBox<TipoEvento> cboTipoEvento;
    @FXML private DatePicker dpFecha;
    @FXML private TextField txtHora;
    @FXML private Spinner<Integer> spDuracionHoras;
    @FXML private Spinner<Integer> spCantidadInvitados;
    @FXML private Evento eventoSeleccionado;

    // Catálogo de servicios disponibles
    @FXML private TableView<ServicioProveedor> tblServicios;
    @FXML private TableColumn<ServicioProveedor, String> clmNombreServicio;
    @FXML private TableColumn<ServicioProveedor, Double> clmCostoUnitario;
    @FXML private TableColumn<ServicioProveedor, UnidadCobro> clmUnidadCobro;
    @FXML private Label lblCostoServicioSeleccionado;
    @FXML private Button btnAgregarServicio;

    // Servicios contratados para el evento
    @FXML private TableView<ServicioProveedor> tblServicioContratado;
    @FXML private TableColumn<ServicioProveedor, String> clmServicioContradado;
    @FXML private TableColumn<ServicioProveedor, String> clmTotalServicio;
    @FXML private Label lblCostoAcumulado;
    @FXML private Button btnQuitarServicio;

    // Acciones del evento
    @FXML private Button btnCotizar;
    @FXML private Button btnEditar;
    @FXML private Button btnConfirmar;
    @FXML private Button btnCancelar;
    @FXML private Button btnVolver;
  
    
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        //Carga los elementos de seleccion, tipoEvento etc.
        tiposEventos =  FXCollections.observableArrayList(TipoEvento.values());
        cboTipoEvento.setItems(tiposEventos);
        spCantidadInvitados.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 500, 1));
        spDuracionHoras.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 24, 1));
        
        // Carga los servicios activos de todos los proveedores activos.
        GestionProveedores gestionProveedores = GestionProveedores.cargarDesdeArchivo();
        ObservableList<ServicioProveedor> serviciosDisponibles = FXCollections.observableArrayList();
        for (Proveedor proveedor : gestionProveedores.obtenerProveedoresActivos()) {
            for (ServicioProveedor servicio : proveedor.getListaServicios()) {
                if (servicio.isActivo()) {
                    serviciosDisponibles.add(servicio);
                }
            }
        }
        tblServicios.setItems(serviciosDisponibles);
        clmCostoUnitario.setCellValueFactory(new PropertyValueFactory<>("costoUnitario"));
        clmNombreServicio.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        clmUnidadCobro.setCellValueFactory(new PropertyValueFactory<>("unidadCobro"));
        

        dpFecha.valueProperty().addListener((obs, anterior, nueva) -> {
            if (nueva != null && nueva.isBefore(LocalDate.now())) {
            Alert mensaje =  new Alert(AlertType.INFORMATION);
            mensaje.setTitle("Fecha no valida");
            mensaje.setHeaderText("fecha no valida.");
            mensaje.initOwner(App.stage);
            mensaje.show();
            dpFecha.setValue(anterior);
            }
        });
       
        btnEditar.setDisable(true);
        btnCancelar.setDisable(true);
        btnConfirmar.setDisable(true);

        
        //Si un evento es selccionado se cargara en el formulario
        Evento ev = PantallaPrincipalController.eventoSeleccionado;
        if (ev != null) {
            
        btnEditar.setDisable(false);
        btnCancelar.setDisable(false);
        btnConfirmar.setDisable(false);
        desactivarBotones();
        
        txtNombreEvento.setText(ev.getNombreEvento());
        txtNombreCliente.setText(ev.getNombreCliente());
        txtContactoCliente.setText(ev.getContactoCliente());
        txtLugarEvento.setText(ev.getLugarEvento());
        cboTipoEvento.setValue(ev.getTipoEvento());
        dpFecha.setValue(ev.getFechaEvento());
        txtHora.setText(ev.getHoraEvento().toString());
        spDuracionHoras.getValueFactory().setValue(ev.getDuracionHorasEvento());
        spCantidadInvitados.getValueFactory().setValue(ev.getCantidadInvitados());
        }
        
        //se carga la asignacion de indices
        indiceEvento = eventos.size()+1;
        
        btnAgregarServicio.disableProperty().bind(tblServicios.getSelectionModel().selectedItemProperty().isNull());
        btnQuitarServicio.disableProperty().bind(tblServicioContratado.getSelectionModel().selectedItemProperty().isNull());
        
        //se guardan los datos del evento en un observablelist despues se guardan en la tabla de servicioscontratados.
        serviciosEvento = FXCollections.observableArrayList();
        if (ev != null) {
            serviciosEvento.addAll(ev.getServiciosEvento());
        }
        tblServicioContratado.setItems(serviciosEvento);
        clmServicioContradado.setCellValueFactory(new PropertyValueFactory("descripcion"));
        clmTotalServicio.setCellValueFactory(cellData -> {
        ServicioProveedor servicio = cellData.getValue();
        double total = servicio.calcularCobro(eventoActual());
        return new SimpleStringProperty(String.format("L.%.2f", total));
         });
        
        //actualiza la tabla al cambiar la cantidad de horas, invitados.
        spCantidadInvitados.valueProperty().addListener((obs, a, n) -> {
            calcularCostoAcumulado();
            tblServicioContratado.refresh();
        });
        spDuracionHoras.valueProperty().addListener((obs, a, n) -> {
            calcularCostoAcumulado();
            tblServicioContratado.refresh();
        });
        
        
        //label interactiva con el servicio seleccionado, muestra el costo que tendra en el evento.
        tblServicios.getSelectionModel().selectedItemProperty().addListener((obs, anterior, seleccionado) -> {
        if (seleccionado != null) {
            calcularCostoServicioSeleccionado();
        }
        });
        
        
        /*cson listeners qeu reaccionan al cambiar las horas,
        cantidad invitados para actualizar las labels reactiva de los precios*/

        calcularCostoAcumulado();
        serviciosEvento.addListener((ListChangeListener<ServicioProveedor>) c -> calcularCostoAcumulado());
        spCantidadInvitados.valueProperty().addListener((obs, a, n) -> {
            calcularCostoAcumulado();
            calcularCostoServicioSeleccionado();
                    });
        spDuracionHoras.valueProperty().addListener((obs, a, n) -> {
            calcularCostoAcumulado();
            calcularCostoServicioSeleccionado();
                    });
        
    }    
    
    private void generarArchivoCotizacion(Evento ev) {

        FileChooser selector = new FileChooser();

        selector.setTitle("Guardar cotizacion");

        selector.getExtensionFilters().add(
                new FileChooser.ExtensionFilter(
                        "Archivos de texto (*.txt)", "*.txt"));

        selector.setInitialFileName(
                String.format("Cotizacion_%03d.txt", ev.getIndice()));

        // Abrir ventana para elegir donde guardar
        File archivo = selector.showSaveDialog(
                btnCotizar.getScene().getWindow());

        // Si el usuario cancela, salir del metodo
        if (archivo == null) {
            return;
        }

        // Comprobar que tenga extension TXT
        if (!archivo.getName().toLowerCase().endsWith(".txt")) {

            archivo = new File(
                    archivo.getAbsolutePath() + ".txt");
        }

        try {

            // Llamar al generador
            GeneradorCotizacion.generar(ev, archivo);

            Alert alerta = new Alert(Alert.AlertType.INFORMATION);

            alerta.setTitle("Cotizacion");
            alerta.setHeaderText(
                    "Cotizacion generada correctamente");

            alerta.setContentText(
                    "El archivo se guardo en:\n"
                    + archivo.getAbsolutePath());

            alerta.showAndWait();

        } catch (IOException | IllegalArgumentException e) {

            Alert alerta = new Alert(Alert.AlertType.ERROR);

            alerta.setTitle("Error");
            alerta.setHeaderText(
                    "No se pudo generar la cotizacion");

            alerta.setContentText(e.getMessage());

            alerta.showAndWait();
        }
    }
    
    
    @FXML
    public void cotizar(){
        if (!validarCampos()) {
            return;
        }

        LocalTime horaEvento = leerHora();

        
        
        /*practicamente esto es: si hubo un evento seleccionado crea una cotizacion 
        a partir de los datos que se agregaron al evento seleccionado.
        sino crea uno nuevo y agregalo a la lista*/
        Evento ev = PantallaPrincipalController.eventoSeleccionado;

        // CREAR UN EVENTO NUEVO
        if (ev == null) {

            ev = new Evento(
                    indiceEvento++,
                    txtNombreEvento.getText(),
                    txtNombreCliente.getText(),
                    txtContactoCliente.getText(),
                    cboTipoEvento.getValue(),
                    dpFecha.getValue(),
                    horaEvento.getHour(),
                    horaEvento.getMinute(),
                    spDuracionHoras.getValue(),
                    txtLugarEvento.getText(),
                    spCantidadInvitados.getValue());

            // Agregar los servicios contratados
            for (ServicioProveedor servicio : serviciosEvento) {
                ev.agregarServicio(servicio);
            }

            eventos.add(ev);

        } else {

            // ACTUALIZAR UN EVENTO EXISTENTE
            ev.setNombreEvento(txtNombreEvento.getText());
            ev.setNombreCliente(txtNombreCliente.getText());
            ev.setContactoCliente(txtContactoCliente.getText());
            ev.setTipoEvento(cboTipoEvento.getValue());
            ev.setFechaEvento(dpFecha.getValue());
            ev.setHoraEvento(horaEvento);
            ev.setDuracionHorasEvento(spDuracionHoras.getValue());
            ev.setLugarEvento(txtLugarEvento.getText());
            ev.setCantidadInvitados(spCantidadInvitados.getValue());
        }

        // Cambiar estado del evento
        ev.setEstadoEvento(EstadoEvento.COTIZADO);

        // Guardar los eventos
        guardarArchivo();

        PantallaPrincipalController.eventoSeleccionado = ev;

        desactivarBotones();

        btnCotizar.setDisable(true);
        btnEditar.setDisable(false);
        btnCancelar.setDisable(false);
        btnConfirmar.setDisable(false);

        // GENERAR EL DOCUMENTO DE COTIZACION
        generarArchivoCotizacion(ev);
    }
    
    @FXML
    public void editar(){
        activarBotones();
        btnCotizar.setDisable(false);
    }
    
    @FXML 
    public void confirmar(){
        Evento ev = PantallaPrincipalController.eventoSeleccionado;
        ev.setEstadoEvento(EstadoEvento.CONFIRMADO);
        PantallaPrincipalController.eventoSeleccionado = null;
        guardarArchivo();
    }
    
    @FXML
    public void cancelar(){
        Evento ev = PantallaPrincipalController.eventoSeleccionado;
        ev.setEstadoEvento(EstadoEvento.CANCELADO);
        PantallaPrincipalController.eventoSeleccionado = null;
        guardarArchivo();
    }

    @FXML
    private void AgregarServicio() {
        ServicioProveedor servicio = tblServicios.getSelectionModel().getSelectedItem();
        if (servicio == null) return;

        boolean yaAgregado = serviciosEvento.stream().anyMatch(servicioExistente ->
                servicioExistente.getDescripcion().trim().equalsIgnoreCase(servicio.getDescripcion().trim())
                && servicioExistente.getCategoria() == servicio.getCategoria()
                && servicioExistente.getUnidadCobro() == servicio.getUnidadCobro()
                && Double.compare(servicioExistente.getCostoUnitario(), servicio.getCostoUnitario()) == 0);

        if (yaAgregado) {
            Alert alerta = new Alert(AlertType.WARNING);
            alerta.setTitle("Servicio duplicado");
            alerta.setHeaderText(null);
            alerta.setContentText("Este servicio ya está agregado al evento.");
            alerta.initOwner(App.stage);
            alerta.showAndWait();
            return;
        }

        serviciosEvento.add(servicio);

        Evento ev = PantallaPrincipalController.eventoSeleccionado;
        if (ev != null) {
            ev.agregarServicio(servicio);
        }
    }

    @FXML
    private void QuitarServicio() {
        ServicioProveedor servicio = tblServicioContratado.getSelectionModel().getSelectedItem();
        if (servicio == null) return;

        serviciosEvento.remove(servicio);

        Evento ev = PantallaPrincipalController.eventoSeleccionado;
        if (ev != null) {
            ev.getServiciosEvento().remove(servicio);
        }
    }
    
    @FXML
    private void cambiarPantallaPrincipal() throws IOException {
        PantallaPrincipalController.eventoSeleccionado = null;
        Stage ventana = (Stage) btnVolver.getScene().getWindow();
        ventana.close();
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
    
    public void limpiar(){
         txtContactoCliente.setText(null); 
         txtLugarEvento.setText(null);
         txtNombreCliente.setText(null);
         txtNombreEvento.setText(null); 
         dpFecha.setValue(null);
         cboTipoEvento.getSelectionModel().select(null);
         spCantidadInvitados.getValueFactory().setValue(1);
         txtHora.clear();
         spDuracionHoras.getValueFactory().setValue(1);
    }

    private void desactivarBotones(){
        txtNombreEvento.setEditable(false);
        txtNombreCliente.setEditable(false);
        txtContactoCliente.setEditable(false);
        txtLugarEvento.setEditable(false);
        txtHora.setEditable(false);
        
        cboTipoEvento.setMouseTransparent(true); 
        dpFecha.setMouseTransparent(true); 
        spDuracionHoras.setMouseTransparent(true); 
        spCantidadInvitados.setMouseTransparent(true); 
        tblServicioContratado.setMouseTransparent(true);
        tblServicios.setMouseTransparent(true);
    }
    
    private void activarBotones(){
        txtNombreEvento.setEditable(true);
        txtNombreCliente.setEditable(true);
        txtContactoCliente.setEditable(true);
        txtLugarEvento.setEditable(true);
        txtHora.setEditable(true);
        
        cboTipoEvento.setMouseTransparent(false); 
        dpFecha.setMouseTransparent(false); 
        spDuracionHoras.setMouseTransparent(false); 
        spCantidadInvitados.setMouseTransparent(false); 
        tblServicioContratado.setMouseTransparent(false);
        tblServicios.setMouseTransparent(false);
    }
    
    //crea una calse anonima a partir de los datos que estan en los cuadros.
    private Evento eventoActual(){
        Evento eventoActual = new Evento(
                    1,
                    txtNombreEvento.getText(),
                    txtNombreCliente.getText(),
                    txtContactoCliente.getText(),
                    cboTipoEvento.getValue(),
                    dpFecha.getValue(),
                    obtenerHoraParaCalculo().getHour(),
                    obtenerHoraParaCalculo().getMinute(),
                    spDuracionHoras.getValue(),
                    txtLugarEvento.getText(),
                    spCantidadInvitados.getValue());
        return eventoActual;
    }

    private boolean validarCampos() {
        if (txtNombreEvento.getText().isBlank()) {
            return mostrarCampoRequerido("Nombre del evento", txtNombreEvento);
        }
        if (txtNombreCliente.getText().isBlank()) {
            return mostrarCampoRequerido("Nombre del cliente", txtNombreCliente);
        }
        if (txtContactoCliente.getText().isBlank()) {
            return mostrarCampoRequerido("Contacto del cliente", txtContactoCliente);
        }
        if (cboTipoEvento.getValue() == null) {
            return mostrarCampoRequerido("Tipo de evento", cboTipoEvento);
        }
        if (dpFecha.getValue() == null) {
            return mostrarCampoRequerido("Fecha", dpFecha);
        }
        if (txtHora.getText().isBlank()) {
            return mostrarCampoRequerido("Hora (formato HH:mm)", txtHora);
        }
        if (!txtHora.getText().trim().matches("(?:[01]?\\d|2[0-3]):[0-5]\\d")) {
            Alert alerta = new Alert(AlertType.WARNING);
            alerta.setTitle("Hora no válida");
            alerta.setHeaderText(null);
            alerta.setContentText("Escribe la hora en formato de 24 horas, por ejemplo 09:30 o 18:45.");
            alerta.initOwner(App.stage);
            alerta.showAndWait();
            txtHora.requestFocus();
            return false;
        }
        if (spDuracionHoras.getValue() == null) {
            return mostrarCampoRequerido("Duración en horas", spDuracionHoras);
        }
        if (txtLugarEvento.getText().isBlank()) {
            return mostrarCampoRequerido("Lugar del evento", txtLugarEvento);
        }
        if (spCantidadInvitados.getValue() == null) {
            return mostrarCampoRequerido("Cantidad de invitados", spCantidadInvitados);
        }
        if (serviciosEvento.isEmpty()) {
            Alert alerta = new Alert(AlertType.WARNING);
            alerta.setTitle("Falta seleccionar un servicio");
            alerta.setHeaderText(null);
            alerta.setContentText("Agrega al menos un servicio antes de cotizar.");
            alerta.initOwner(App.stage);
            alerta.showAndWait();
            return false;
        }
        return true;
    }

    private boolean mostrarCampoRequerido(String nombreCampo, Control control) {
        Alert alerta = new Alert(AlertType.WARNING);
        alerta.setTitle("Campo requerido");
        alerta.setHeaderText(null);
        alerta.setContentText("Completa el campo: " + nombreCampo + ".");
        alerta.initOwner(App.stage);
        alerta.showAndWait();
        control.requestFocus();
        return false;
    }

    private LocalTime leerHora() {
        String[] partesHora = txtHora.getText().trim().split(":");
        return LocalTime.of(Integer.parseInt(partesHora[0]), Integer.parseInt(partesHora[1]));
    }

    private LocalTime obtenerHoraParaCalculo() {
        if (txtHora.getText() == null
                || !txtHora.getText().trim().matches("(?:[01]?\\d|2[0-3]):[0-5]\\d")) {
            return LocalTime.MIDNIGHT;
        }
        return leerHora();
    }
    
    //metodo que carga datos en la label del servicio seleccionado.
    private void calcularCostoServicioSeleccionado(){
        ServicioProveedor servicioActual = tblServicios.getSelectionModel().getSelectedItem();
         Double costo = servicioActual.calcularCobro(eventoActual());
        
         lblCostoServicioSeleccionado.setText(String.format("L.%.2f",costo));
    }
    
    //para label de costo acumulado.
    private void calcularCostoAcumulado() {
        Evento actual = eventoActual();
        double total = 0;
        for (ServicioProveedor s : serviciosEvento) {
            total += s.calcularCobro(actual);
        }
        lblCostoAcumulado.setText(String.format("L.%.2f", total));
    }
    
}
