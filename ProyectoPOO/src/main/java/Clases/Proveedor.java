
package Clases;

import java.util.ArrayList;

public class Proveedor {
    private String nombre; 
    private String contacto;  
    private boolean activo; 
    private ArrayList<ServicioProveedor> listaServicios; 

    public Proveedor(String nombre, String contacto, boolean activo, ArrayList<ServicioProveedor> listaServicios) {
        this.nombre = nombre;
        this.contacto = contacto;
        this.activo = activo;
        this.listaServicios = listaServicios;
    }

    public String getNombre() {
        return nombre;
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

    public void setNombre(String nombre) {
        this.nombre = nombre;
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
