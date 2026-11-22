
package Clases;

import java.io.Serializable;
import java.util.ArrayList;

public class Proveedor implements Serializable{
    private String nombreRazonSocial; 
    private String contacto;  
    private boolean activo; 
    private ArrayList<ServicioProveedor> listaServicios;

    public Proveedor(String nombreRazonSocial, String contacto, boolean activo, ArrayList<ServicioProveedor> listaServicios) {
        this.nombreRazonSocial = nombreRazonSocial;
        this.contacto = contacto;
        this.activo = activo;
        this.listaServicios = listaServicios;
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
    
    
}
