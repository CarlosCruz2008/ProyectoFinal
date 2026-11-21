
package Clases;

import java.io.Serializable;
import java.time.LocalDateTime;


public class Evento implements Serializable{
    
    private String nombreEvento;
    private String nombreCliente;
    private String contactoCliente;
    private TipoEvento tipoEvento;
    private LocalDateTime fechaHoraEvento;
    private int duracionHorasEvento;
    private String lugarEvento;
    private int cantidadInvitados;
    private EstadoEvento estadoEvento;

    public Evento(String nombreEvento, String nombreCliente, 
            String contactoCliente, TipoEvento tipoEvento, 
            LocalDateTime fechaHoraEvento, int duracionHorasEvento, 
            String lugarEvento, int cantidadInvitados, EstadoEvento estadoEvento) {
        
        this.nombreEvento = nombreEvento;
        this.nombreCliente = nombreCliente;
        this.contactoCliente = contactoCliente;
        this.tipoEvento = tipoEvento;
        this.fechaHoraEvento = fechaHoraEvento;
        this.lugarEvento = lugarEvento;
        this.estadoEvento = estadoEvento;
        
        setDuracionHorasEvento(duracionHorasEvento);
        setCantidadInvitados(cantidadInvitados);
    }

    public String getNombreEvento() {
        return nombreEvento;
    }

    public void setNombreEvento(String nombreEvento) {
        this.nombreEvento = nombreEvento;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getContactoCliente() {
        return contactoCliente;
    }

    public void setContactoCliente(String contactoCliente) {
        this.contactoCliente = contactoCliente;
    }

    public TipoEvento getTipoEvento() {
        return tipoEvento;
    }

    public void setTipoEvento(TipoEvento tipoEvento) {
        this.tipoEvento = tipoEvento;
    }

    public LocalDateTime getFechaHoraEvento() {
        return fechaHoraEvento;
    }

    public void setFechaHoraEvento(LocalDateTime fechaHoraEvento) {
        this.fechaHoraEvento = fechaHoraEvento;
    }

    public int getDuracionHorasEvento() {
        return duracionHorasEvento;
    }

    public void setDuracionHorasEvento(int duracionHorasEvento) {
        if(duracionHorasEvento>0){
        this.duracionHorasEvento = duracionHorasEvento;
        }
    }

    public String getLugarEvento() {
        return lugarEvento;
    }

    public void setLugarEvento(String lugarEvento) {
        this.lugarEvento = lugarEvento;
    }

    public int getCantidadInvitados() {
        return cantidadInvitados;
    }

    public void setCantidadInvitados(int cantidadInvitados) {
        if(cantidadInvitados>0){
        this.cantidadInvitados = cantidadInvitados;
        }
    }

    public EstadoEvento getEstadoEvento() {
        return estadoEvento;
    }

    public void setEstadoEvento(EstadoEvento estadoEvento) {
        this.estadoEvento = estadoEvento;
    }
    
    
    
    
    
}
