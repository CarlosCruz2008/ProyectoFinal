/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.proyectopoo;

import Clases.EstadoEvento;
import Clases.Evento;
import Clases.ResumenTipoEvento;
import Clases.TipoEvento;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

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
    private TableView<Evento> tbTablaFechas;
    
    @FXML
    private TableView<ResumenTipoEvento> tbTablaEventos;
     
    @FXML
    private Button btConsultarPorFecha;
    
    @FXML
    private Button btConsultarPorTipo;
    
    @FXML
    private Label cantidadFecha;
    
    @FXML
    private Label cantidadTipo;
    
    @FXML
    private Label resultadosFecha;
    
    @FXML
    private Label resultadosTipo;
    
    @FXML
    private Button btnVolver;
    
    //Columnas tabla por fecha
    @FXML
    private TableColumn<Evento, String> tbclmNombreEvento;

    @FXML
    private TableColumn<Evento, LocalDate> tblclmFechaEvento;
    
    @FXML
    private TableColumn<Evento, String> tblclmCostoPorFecha;
    
    //Columna tabla por tipo de evento
    
    @FXML
    private TableColumn<ResumenTipoEvento, Integer>  tblclmCantidadEvento;
    
    @FXML
    private TableColumn<ResumenTipoEvento, Double> tblclmCostoPorTipo;

    @FXML
    private TableColumn<ResumenTipoEvento, Double> tblclmCostoPromedio;
  
    @FXML
    private TableColumn<ResumenTipoEvento, TipoEvento> tblclmTipoEvento;

    
    //Listas segun la fecha y su tipo
    private ObservableList<Evento> listaPorFecha;
    private ObservableList<ResumenTipoEvento> listaPorTipo;
     
    
    
    
    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        listaPorFecha=FXCollections.observableArrayList();
        listaPorTipo=FXCollections.observableArrayList();
        
        tbTablaFechas.setItems(listaPorFecha);
        tbTablaEventos.setItems(listaPorTipo);
        
        tbclmNombreEvento.setCellValueFactory(new PropertyValueFactory<>("nombreEvento"));
        tblclmFechaEvento.setCellValueFactory(new PropertyValueFactory<>("fechaEvento"));
        tblclmCostoPorFecha.setCellValueFactory(new PropertyValueFactory<>("CostoTotalFormato"));
        
        tblclmCantidadEvento.setCellValueFactory(new PropertyValueFactory<>("cantidadEventos"));
        tblclmTipoEvento.setCellValueFactory(new PropertyValueFactory<>("tipoEvento"));
        tblclmCostoPorTipo.setCellValueFactory(new PropertyValueFactory<>("montoTotalFormato"));
        tblclmCostoPromedio.setCellValueFactory(new PropertyValueFactory<>("costoPromedioFormato"));
        
    }    
    
    
    
    //Comportamientos
    
    @FXML
    public void volverPantallaPrincipal() throws IOException{
        Stage ventana = (Stage) btnVolver.getScene().getWindow();
        ventana.close();
    }
    
    
    @FXML
    public void ConsultarPorTipo(){
        LocalDate fechaInicial = dpFechaInicial.getValue();
        LocalDate fechaFinal = dpFechaFinal.getValue();
        
        //Si ambas fechas no estan ingresadas
        if(fechaInicial==null || fechaFinal==null){
            cantidadTipo.setText("Introduzca ambas fechas");
            resultadosTipo.setText("Total Facturado: L. 0.00");
            
            listaPorTipo.clear();
            
            return;
        }
        
        //Si la fecha inicial es despues que la final
        if(fechaInicial.isAfter(fechaFinal)){
            cantidadTipo.setText("Rango de fechas invalido");
            resultadosTipo.setText("Total Facturado: L. 0.00");
            
            listaPorTipo.clear();
            
            return;
        }
        
        listaPorTipo.clear();

        
        double totalFacturado=0;
        int cantidadGeneral=0;
        
        for(TipoEvento a: TipoEvento.values()){
            ResumenTipoEvento resumen = new ResumenTipoEvento(a);
            boolean estaEnRango = false;
            
            for(Evento evento: PantallaPrincipalController.eventos){
                if((evento.getFechaEvento().isEqual(fechaInicial) || evento.getFechaEvento().isAfter(fechaInicial)) 
                    && (evento.getFechaEvento().isEqual(fechaFinal) || evento.getFechaEvento().isBefore(fechaFinal))){
                    
                    estaEnRango=true;
             
                }
                
                if(estaEnRango && evento.getTipoEvento()==a && evento.getEstadoEvento()!=EstadoEvento.CANCELADO){
                    resumen.registrarEvento(evento.getCostoTotal());
                    totalFacturado+=evento.getCostoTotal();
                    cantidadGeneral++;
                }
            }
            
            if(resumen.getCantidadEventos()>0){
                resumen.calcularPromedio();
                listaPorTipo.add(resumen);
            }
        }
        
        if(cantidadGeneral==0){
            cantidadTipo.setText("No hay eventos en este perido de tiempo");
            resultadosTipo.setText("Total Facturado: L. 0.00");
        }else{
            cantidadTipo.setText("Cantidad de eventos: " + cantidadGeneral);
            resultadosTipo.setText("Total Facturado: L. " + totalFacturado);
        }
        
    }
    
    @FXML
    public void ConsultarPorFecha(){
        
        LocalDate fechaInicial = dpFechaInicial.getValue();
        LocalDate fechaFinal = dpFechaFinal.getValue();
        
        //Si ambas fechas no estan ingresadas
        if(fechaInicial==null || fechaFinal==null){
            cantidadFecha.setText("Introduzca ambas fechas");
            resultadosFecha.setText("Total Facturado: L. 0.00");
            
            listaPorFecha.clear();
            
            return;
        }
        
        //Si la fecha inicial es despues que la final
        if(fechaInicial.isAfter(fechaFinal)){
            cantidadFecha.setText("Rango de fechas invalido");
            resultadosFecha.setText("Total Facturado: L. 0.00");
            
            listaPorFecha.clear();
            
            return;
        }
        
        
        listaPorFecha.clear();
        
        
        double totalFacturado=0;
        int cantidadEventos=0;
        
        //Comprobar si esta en el rango de fechas
        for(Evento a: PantallaPrincipalController.eventos){
            boolean estaEnRango = false;
            
            if((a.getFechaEvento().isEqual(fechaInicial) || a.getFechaEvento().isAfter(fechaInicial)) 
                    && (a.getFechaEvento().isEqual(fechaFinal) || a.getFechaEvento().isBefore(fechaFinal))){
                    
                estaEnRango=true;
            }
            
            if(estaEnRango && (a.getEstadoEvento() != EstadoEvento.CANCELADO)){
                listaPorFecha.add(a);
                totalFacturado+=a.getCostoTotal();
                cantidadEventos++;
            }
            
            //Si no hay eventos
            
            if(cantidadEventos==0){
                cantidadFecha.setText("No hay eventos en este periodo de fechas");
                resultadosFecha.setText("Total Facturado: L. 0.00");
            }else{//Si hay eventos
                cantidadFecha.setText("Cantidad eventos: " + cantidadEventos);
                resultadosFecha.setText("Total Facturado: L. " + totalFacturado);
            }
        }
    }
    
    
}
