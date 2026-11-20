/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.util.ArrayList;

/**
 *
 * @author DELL
 */
public class Proveedor {
    private String nombreRazonSocial; 
    private String telefono; 
    private String correo; 
    private boolean activo; 
    private ArrayList<ServicioProveedor> listaServicios; 
    
    
    public Proveedor(String nombreRazonSocial,String telefono,String correo,  boolean activo){
        this.activo= activo; 
        this.correo= correo; 
        this.nombreRazonSocial= nombreRazonSocial; 
        this.telefono= telefono; 
        this.listaServicios= new ArrayList<>(); 
    }

    public String getNombreRazonSocial() {
        return nombreRazonSocial;
    }

    public void setNombreRazonSocial(String nombreRazonSocial) {
        this.nombreRazonSocial = nombreRazonSocial;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
