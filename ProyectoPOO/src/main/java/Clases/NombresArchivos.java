/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package Clases;


public enum NombresArchivos {
    
    ARCHIVO_EVENTOS("Eventos.txt"),
    ARCHIVO_PROVEEDORES("Proveedores.txt"),
    ARCHIVO_SERVICIOS("Servicios.txt");
    
    private final String texto;

    NombresArchivos(String texto) {
        this.texto = texto;
    }

    public String getTexto() {
        return texto;
    }

    @Override
    public String toString() {
        return texto;
    }
}
