/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author DELL
 */
public class ServicioProveedor {
    private String descripcion; 
    private CategoriaServicio categoria; 
    private double costoUnitario; 
    private String unidadCobro; //podria ser un enum este atributo tmb 

    
    public ServicioProveedor(String descripcion, CategoriaServicio categoria, double costoUnitario, String unidadCobro){
        this.categoria= categoria; 
        this.costoUnitario= costoUnitario; 
        this.descripcion= descripcion; 
        this.unidadCobro= unidadCobro;
    }
    
    //falta la clase Evento para tomar los atributos de ahi y terminar metodo
    public double UnidadCobro(){
        double total= 0.0; 
        
        if(unidadCobro.equalsIgnoreCase("Por Invitado")){
            
        }
        
        
        return total; 
    }
    
    
    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public CategoriaServicio getCategoria() {
        return categoria;
    }

    public void setCategoria(CategoriaServicio categoria) {
        this.categoria = categoria;
    }

    public double getCostoUnitario() {
        return costoUnitario;
    }

    public void setCostoUnitario(double costoUnitario) {
        this.costoUnitario = costoUnitario;
    }

    public String getUnidadDeCobro() {
        return unidadCobro;
    }

    public void setUnidadDeCobro(String unidadDeCobro) {
        this.unidadCobro = unidadDeCobro;
    }
    
    
    
    
    
}
