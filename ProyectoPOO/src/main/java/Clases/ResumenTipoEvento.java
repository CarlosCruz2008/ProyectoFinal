/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Javier Eduardo
 */
public class ResumenTipoEvento {
    
    //Variables para clasificar la segunda lista de los reportes
    private TipoEvento tipoEvento;
    private int cantidadEventos;
    private double montoTotal;
    private double costoPromedio;
    
    //Constructor donde recibiermos los datos de los eventos guardados anteriormente

    public ResumenTipoEvento(TipoEvento tipoEvento) {
        this.tipoEvento = tipoEvento;
        this.cantidadEventos = 0;
        this.montoTotal = 0;
        this.costoPromedio = 0;
    }
    
    //Accesores

    public TipoEvento getTipoEvento() {
        return tipoEvento;
    }

    public int getCantidadEventos() {
        return cantidadEventos;
    }

    public double getMontoTotal() {
        return montoTotal;
    }

    public double getCostoPromedio() {
        return costoPromedio;
    }
    
    //No hay necesidad de usar setters ya que solo mostrarmos datos de los objetos
    
    //Metodos
    public String getMontoTotalFormato(){
        return String.format("L. %.2f", montoTotal);
    }
    
    public String getCostoPromedioFormato(){
        return String.format("L. %.2f", costoPromedio);
    }
    
    public void registrarEvento(double costo){
        cantidadEventos++;
        montoTotal+=costo;
    }
    
    public void calcularPromedio(){
        if(cantidadEventos>0){
            costoPromedio=montoTotal/cantidadEventos;
        }
    }
}
