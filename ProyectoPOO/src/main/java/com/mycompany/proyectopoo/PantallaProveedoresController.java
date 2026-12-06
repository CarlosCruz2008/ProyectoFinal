/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.proyectopoo;

import Clases.*;
import java.io.IOException;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

/**
 *
 * @author DELL
 */
public class PantallaProveedoresController {
    
    //primero los nombres de los fx:id de c/u sobreescritos
    
    //controles de la parte de proveedores
    @FXML private Button btnVolver;
    @FXML private TableView<Proveedor> tlbProveedor; 
    @FXML private TableColumn<Proveedor, String> colNombreProv; 
    @FXML private TableColumn<Proveedor, String> colContactoProv; 
    @FXML private TableColumn<Proveedor, String> colEstadoProv;
    
    @FXML private TextField txtNombreProv;
    @FXML private TextField txtContactoProv;
    
    //controles de la parte de servicios de los proveedores
    @FXML private TableView<ServicioProveedor> tblServicios; 
    @FXML private TableColumn<ServicioProveedor, String> colDescripcion; 
    @FXML private TableColumn<ServicioProveedor, CategoriaServicio> colCategoria; //enum 
    @FXML private TableColumn<ServicioProveedor, Double> colCostoUnit; //un metodo retorna este double 
    @FXML private TableColumn<ServicioProveedor, UnidadCobro> colUnidadCobro; //enum 
    @FXML private TableColumn<ServicioProveedor, String> colEstadoServicio;
    
    @FXML private TextField txtDescripcion;
    @FXML private ComboBox<CategoriaServicio> cboCategoria;
    @FXML private TextField txtCostoUnitario;
    @FXML private ComboBox<UnidadCobro> cboUnidadCobro;
    
    //arraylist con observablelist, asi en las columnas se reflejaran sus cambios inmediatos 
    private GestionProveedores gestionProveedores; 
    private ObservableList<Proveedor> listaObservableProveedores;
    private ObservableList<ServicioProveedor> listaObservableServicios;
    
    @FXML
    public void initialize() {
        gestionProveedores = GestionProveedores.cargarDesdeArchivo();
        if (gestionProveedores.getListaProveedores().isEmpty()) {
            cargarDatosIniciales(); //si en archivo no existe aun se llama al metodo de abajo para que los cargue 
        }

        listaObservableProveedores = FXCollections.observableArrayList(
                gestionProveedores.getListaProveedores()
        );
        
        tlbProveedor.setItems(listaObservableProveedores);

        listaObservableServicios = FXCollections.observableArrayList();
        tblServicios.setItems(listaObservableServicios);

        cboCategoria.setItems(FXCollections.observableArrayList(CategoriaServicio.values()));
        cboUnidadCobro.setItems(FXCollections.observableArrayList(UnidadCobro.values()));

        //columnas de Proveedor
        colNombreProv.setCellValueFactory(new PropertyValueFactory<>("nombreRazonSocial"));
        colContactoProv.setCellValueFactory(new PropertyValueFactory<>("contacto"));
        colEstadoProv.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().isActivo() ? "Activo": "Inactivo")); //esta forma lo mostro la ing en clase

        //columnas de Servicios del Proveedor
        colDescripcion.setCellValueFactory(new PropertyValueFactory<>("descripcion"));
        colCategoria.setCellValueFactory(new PropertyValueFactory<>("categoria"));
        colCostoUnit.setCellValueFactory(new PropertyValueFactory<>("costoUnitario"));
        colUnidadCobro.setCellValueFactory(new PropertyValueFactory<>("unidadCobro"));
        colEstadoServicio.setCellValueFactory(cellData-> new SimpleStringProperty(cellData.getValue().isActivo() ? "Activo" :"Inactivo"));

        tlbProveedor.getSelectionModel().selectedItemProperty().addListener(
                (obs, anterior, seleccionado) -> cargarProveedorSeleccionado(seleccionado)
        );

        tblServicios.getSelectionModel().selectedItemProperty().addListener(
                (obs, anterior, seleccionado) -> cargarServicioSeleccionado(seleccionado)
        );
    }

    //Acciones del proveedor/botones
    @FXML
    public void guardarProveedor(ActionEvent event) {
        String nombre = txtNombreProv.getText().trim();
        String contacto = txtContactoProv.getText().trim();

        if (nombre.isEmpty() || contacto.isEmpty()) {
            mostrarAlerta(AlertType.WARNING, "Campos incompletos",
                    "Ingresa el nombre o razon social y el contacto del proveedor.");
            return;
        }

        Proveedor seleccionado = tlbProveedor.getSelectionModel().getSelectedItem();

        if (seleccionado != null) {
            boolean modificado = gestionProveedores.modificarProveedor(
                    seleccionado.getIdentificador(), nombre, contacto);
            if (!modificado) {
                mostrarAlerta(AlertType.ERROR, "Error",
                        "No se encontro el proveedor para actualizarlo.");
                return;
            }
            listaObservableProveedores.setAll(gestionProveedores.getListaProveedores());
            mostrarAlerta(AlertType.INFORMATION, "Proveedor actualizado",
                    "Los datos del proveedor se actualizaron correctamente.");
        } else {
            Proveedor nuevo = new Proveedor(0, nombre, contacto, true);
            gestionProveedores.agregarProveedor(nuevo);
            listaObservableProveedores.setAll(gestionProveedores.getListaProveedores());
            mostrarAlerta(AlertType.INFORMATION, "Proveedor registrado",
                    "El proveedor se registro correctamente.");
        }

        gestionProveedores.guardarEnArchivo();
        tlbProveedor.refresh();
        limpiarProveedor(null);
    }

    @FXML
    public void desactivarProveedor(ActionEvent event) {
        Proveedor seleccionado = tlbProveedor.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta(AlertType.WARNING, "Sin seleccion",
                    "Selecciona un proveedor de la tabla para desactivarlo.");
            return;
        }

        if (!seleccionado.isActivo()) {
            mostrarAlerta(AlertType.INFORMATION, "Aviso",
                    "Este proveedor ya se encuentra inactivo.");
            return;
        }

        Alert confirmacion = new Alert(AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar desactivacion");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("Estas seguro de que deseas desactivar al proveedor "
                + seleccionado.getNombreRazonSocial() + "?");

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            gestionProveedores.darDeBajaProveedor(seleccionado.getIdentificador());
            listaObservableProveedores.setAll(gestionProveedores.getListaProveedores());
            gestionProveedores.guardarEnArchivo();
            tlbProveedor.refresh();
            limpiarProveedor(null);
        }
    }

    @FXML
    public void activarProveedor(ActionEvent event) {
        Proveedor seleccionado = tlbProveedor.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta(AlertType.WARNING, "Sin seleccion",
                    "Selecciona un proveedor de la tabla para activarlo.");
            return;
        }

        if (seleccionado.isActivo()) {
            mostrarAlerta(AlertType.INFORMATION, "Aviso",
                    "Este proveedor ya se encuentra activo.");
            return;
        }

        seleccionado.setActivo(true);
        gestionProveedores.guardarEnArchivo();
        tlbProveedor.refresh();
        limpiarProveedor(null);
        mostrarAlerta(AlertType.INFORMATION, "Proveedor activado",
                "El proveedor ha sido activado nuevamente.");
    }

    @FXML
    public void limpiarProveedor(ActionEvent event) {
        txtNombreProv.clear();
        txtContactoProv.clear();
        tlbProveedor.getSelectionModel().clearSelection();
        listaObservableServicios.clear();
        limpiarServicio(null);
        txtNombreProv.requestFocus();
    }

    //botones o acciones de servicios proveedor 
    @FXML
    public void guardarServicio(ActionEvent event) {
        Proveedor proveedorSeleccionado = tlbProveedor.getSelectionModel().getSelectedItem();

        if (proveedorSeleccionado == null){
            mostrarAlerta(AlertType.WARNING, "Sin proveedor seleccionado",
                    "Primero selecciona un proveedor de la tabla.");
            return;
        }

        String descripcion = txtDescripcion.getText().trim();
        CategoriaServicio categoria = cboCategoria.getValue();
        UnidadCobro unidad = cboUnidadCobro.getValue();
        String textoCosto = txtCostoUnitario.getText().trim();

        if (descripcion.isEmpty() || categoria == null || unidad == null || textoCosto.isEmpty()){
            mostrarAlerta(AlertType.WARNING, "Campos incompletos",
                    "Completa descripcion, categoria, costo unitario y unidad de cobro.");
            return;
        }

        double costo;
        try {
            costo = Double.parseDouble(textoCosto);
            if (costo <= 0) {
                mostrarAlerta(AlertType.WARNING, "Costo invalido",
                        "El costo unitario debe ser mayor a cero.");
                return;
            }
        } catch (NumberFormatException e){
            mostrarAlerta(AlertType.ERROR, "Formato incorrecto",
                    "El costo unitario debe ser un numero valido (ejemplo: 100.00).");
            return;
        }

        ServicioProveedor servicioSeleccionado = tblServicios.getSelectionModel().getSelectedItem();

        if (servicioSeleccionado != null) {
            servicioSeleccionado.setDescripcion(descripcion);
            servicioSeleccionado.setCategoria(categoria);
            servicioSeleccionado.setCostoUnitario(costo);
            servicioSeleccionado.setUnidadCobro(unidad);
            mostrarAlerta(AlertType.INFORMATION, "Servicio actualizado",
                    "Los datos del servicio se actualizaron correctamente.");
        } else {
            ServicioProveedor nuevoServicio = new ServicioProveedor(descripcion, categoria, costo, unidad);
            boolean agregado = gestionProveedores.agregarServicioAProveedor(
                    proveedorSeleccionado.getIdentificador(), nuevoServicio);
            if (!agregado) {
                mostrarAlerta(AlertType.ERROR, "Error",
                        "No se pudo agregar el servicio al proveedor.");
                return;
            }
            listaObservableServicios.setAll(proveedorSeleccionado.getListaServicios());
            mostrarAlerta(AlertType.INFORMATION, "Servicio agregado",
                    "El servicio se agrego al catalogo del proveedor.");
        }

        gestionProveedores.guardarEnArchivo();
        tblServicios.refresh();
        limpiarServicio(null);
    }

    @FXML
    public void desactivarServicio(ActionEvent event) {
        ServicioProveedor servicioSeleccionado = tblServicios.getSelectionModel().getSelectedItem();

        if (servicioSeleccionado == null) {
            mostrarAlerta(AlertType.WARNING, "Sin seleccion",
                    "Selecciona un servicio de la tabla para desactivarlo.");
            return;
        }

        if (!servicioSeleccionado.isActivo()) {
            mostrarAlerta(AlertType.INFORMATION, "Aviso",
                    "Este servicio ya se encuentra inactivo.");
            return;
        }

        Alert confirmacion = new Alert(AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar desactivacion");
        confirmacion.setHeaderText(null);
        confirmacion.setContentText("Estas seguro de que deseas desactivar el servicio \""
                + servicioSeleccionado.getDescripcion() + "\"?");

        if (confirmacion.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            servicioSeleccionado.setActivo(false);
            gestionProveedores.guardarEnArchivo();
            tblServicios.refresh();
            limpiarServicio(null);
        }
    }

    @FXML
    public void activarServicio(ActionEvent event) {
        ServicioProveedor servicioSeleccionado = tblServicios.getSelectionModel().getSelectedItem();

        if (servicioSeleccionado == null){
            mostrarAlerta(AlertType.WARNING, "Sin seleccion",
                    "Selecciona un servicio de la tabla para activarlo.");
            return;
        }

        if (servicioSeleccionado.isActivo()){
            mostrarAlerta(AlertType.INFORMATION, "Aviso",
                    "Este servicio ya se encuentra activo.");
            return;
        }

        servicioSeleccionado.setActivo(true);
        gestionProveedores.guardarEnArchivo();
        tblServicios.refresh();
        limpiarServicio(null);
        mostrarAlerta(AlertType.INFORMATION, "Servicio activado",
                "El servicio ha sido activado nuevamente.");
    }

    @FXML
    public void limpiarServicio(ActionEvent event) {
        txtDescripcion.clear();
        txtCostoUnitario.clear();
        cboCategoria.getSelectionModel().clearSelection();
        cboUnidadCobro.getSelectionModel().clearSelection();
        tblServicios.getSelectionModel().clearSelection();
    }
    
    @FXML
    private void cambiarPantallaPrincipal() throws IOException {
        Stage ventana = (Stage) btnVolver.getScene().getWindow();
        ventana.close();
    }

    //metodos para reutilizar o auxiliares
    private void cargarProveedorSeleccionado(Proveedor proveedor) {
        if (proveedor != null) {
            txtNombreProv.setText(proveedor.getNombreRazonSocial());
            txtContactoProv.setText(proveedor.getContacto());
            listaObservableServicios.setAll(proveedor.getListaServicios());
            limpiarServicio(null);
        }
    }

    private void cargarServicioSeleccionado(ServicioProveedor servicio) {
        if (servicio != null) {
            txtDescripcion.setText(servicio.getDescripcion());
            cboCategoria.setValue(servicio.getCategoria());
            txtCostoUnitario.setText(String.valueOf(servicio.getCostoUnitario()));
            cboUnidadCobro.setValue(servicio.getUnidadCobro());
        }
    }

    private void cargarDatosIniciales() {
        Proveedor p1 = new Proveedor(0, "Banquetes Lux", "2234-5678", true); //inician con un identificador 0, pero antes de meterse al array que los ocntiene, se les asignara su identificador propio  y inico 
        p1.agregarServicio(new ServicioProveedor("Menu de tres tiempos", CategoriaServicio.ALIMENTACION, 600.00, UnidadCobro.POR_INVITADO));
        p1.agregarServicio(new ServicioProveedor("Mesa de postres", CategoriaServicio.ALIMENTACION, 4500.00, UnidadCobro.POR_EVENTO));

        Proveedor p2 = new Proveedor(0, "Mobiliaria HN", "infomobiliariohn@gmail.com", true);
        p2.agregarServicio(new ServicioProveedor("Alquiler de sillas Tiffany", CategoriaServicio.MOBILIARIO, 150.00, UnidadCobro.POR_INVITADO));
        p2.agregarServicio(new ServicioProveedor("Toldo blanco 10x10", CategoriaServicio.MOBILIARIO, 3500.00, UnidadCobro.POR_EVENTO));

        Proveedor p3 = new Proveedor(0, "Sonidos y Luces HN", "sonidospro@gmail.hn", true);
        p3.agregarServicio(new ServicioProveedor("Sonido e iluminacion", CategoriaServicio.SONIDO_LUCES, 8500.00, UnidadCobro.POR_EVENTO));
        p3.agregarServicio(new ServicioProveedor("DJ en vivo", CategoriaServicio.SONIDO_LUCES, 1500.00, UnidadCobro.POR_HORA));

        Proveedor p4 = new Proveedor(0, "Foto Estudio Garcia", "fotoestudiohn@gmail.com", true);
        p4.agregarServicio(new ServicioProveedor("Fotografia y video", CategoriaServicio.FOTOGRAFIA, 1200.00, UnidadCobro.POR_HORA));

        gestionProveedores.agregarProveedor(p1);
        gestionProveedores.agregarProveedor(p2);
        gestionProveedores.agregarProveedor(p3);
        gestionProveedores.agregarProveedor(p4);
        gestionProveedores.guardarEnArchivo();
    }

    private void mostrarAlerta(AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
    
}
