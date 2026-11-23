
package Clases;

import java.io.Serializable;
import java.util.ArrayList;


public class Proveedor  implements Serializable{



    private String nombreRazonSocial; 
    private String contacto;  
    private boolean activo; 
    private ArrayList<ServicioProveedor> listaServicios;
    private int identificador; 

    

    public Proveedor(int identificador, String nombreRazonSocial, String contacto, boolean activo) {
        this.identificador = identificador;
        this.nombreRazonSocial = nombreRazonSocial;
        this.contacto = contacto;
        this.activo = activo;
        this.listaServicios = new ArrayList<>();
    }

    
    
    
    public void agregarServicio(ServicioProveedor servicio){
        listaServicios.add(servicio); 
    }
    
    public void eliminarServicio(ServicioProveedor servicio){
        listaServicios.remove(servicio); 
    
    }
    
    
    public String getNombreRazonSocial() {
        return nombreRazonSocial;
    }

    public String getContacto() {
        return contacto;
    }

    public boolean isActivo() {
        return activo;
    }

    public ArrayList<ServicioProveedor> getListaServicios() {
        return listaServicios;
    }

    public void setNombreRazonSocial(String nombre) {
        this.nombreRazonSocial = nombre;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public void setListaServicios(ArrayList<ServicioProveedor> listaServicios) {
        this.listaServicios = listaServicios;
    }
    
    public int getIdentificador() {
        return identificador;
    }
    
    public void setIdentificador(int identificador) {
        this.identificador = identificador;
    }
    
}
