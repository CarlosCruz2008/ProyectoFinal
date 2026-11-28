
package Clases;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;


public class Evento implements Serializable{
    
    private int indice;
    private String nombreEvento;
    private String nombreCliente;
    private String contactoCliente;
    private TipoEvento tipoEvento;
    private LocalDate fechaEvento;
    private LocalTime horaEvento;
    private int duracionHorasEvento;
    private String lugarEvento;
    private int cantidadInvitados;
    private EstadoEvento estadoEvento;
    
    private ArrayList<ServicioProveedor> serviciosEvento;

    public Evento(int indice,String nombreEvento, String nombreCliente, 
            String contactoCliente, TipoEvento tipoEvento, 
            LocalDate fechaEvento,int hora,int minuto, int duracionHorasEvento, 
            String lugarEvento, int cantidadInvitados) {
        
        this.indice = indice;
        this.estadoEvento = EstadoEvento.COTIZADO;
        this.serviciosEvento = new ArrayList<>();
        this.nombreEvento = nombreEvento;
        this.nombreCliente = nombreCliente;
        this.contactoCliente = contactoCliente;
        this.tipoEvento = tipoEvento;
        this.fechaEvento = fechaEvento;
        this.horaEvento = LocalTime.of(hora,minuto);
        this.lugarEvento = lugarEvento;
        this.duracionHorasEvento = duracionHorasEvento;
        this.cantidadInvitados = cantidadInvitados;
    }

    public int getIndice() {
        return indice;
    }

    public void setIndice(int indice) {
        this.indice = indice;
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

    public LocalDate getFechaEvento() {
        return fechaEvento;
    }

    public void setFechaEvento(LocalDate fechaEvento) {
        this.fechaEvento = fechaEvento;
    }

    public LocalTime getHoraEvento() {
        return horaEvento;
    }

    public void setHoraEvento(LocalTime horaEvento) {
        this.horaEvento = horaEvento;
    }

    public int getDuracionHorasEvento() {
        return duracionHorasEvento;
    }

    public void setDuracionHorasEvento(int duracionHorasEvento) {
        this.duracionHorasEvento = duracionHorasEvento;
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
        this.cantidadInvitados = cantidadInvitados;
    }

    public EstadoEvento getEstadoEvento() {
        return estadoEvento;
    }

    public void setEstadoEvento(EstadoEvento estadoEvento) {
        this.estadoEvento = estadoEvento;
    }

    public ArrayList<ServicioProveedor> getServiciosEvento() {
        return serviciosEvento;
    }

    public void setServiciosEvento(ArrayList<ServicioProveedor> serviciosEvento) {
        this.serviciosEvento = serviciosEvento;
    }
    
    public void agregarServicio(ServicioProveedor servicio){
        serviciosEvento.add(servicio);
    }
    
    //esta funcion no es un getter de un atributo, sirve para mandarselo a la columna de costo total.
    public String getCostoTotalFormato(){
        double subtotal = 0;
        double total = 0;
        for( ServicioProveedor s: serviciosEvento){
            subtotal+=s.calcularCobro(this);
        }
        total = subtotal + (subtotal*0.15);
        return String.format("L.%.2f",total);
    }
    
    public double getCostoTotal(){
        double subtotal = 0;
        double total = 0;
        for( ServicioProveedor s: serviciosEvento){
            subtotal+=s.calcularCobro(this);
        }
        total = subtotal + (subtotal*0.15);
        return total;
    }
    
    public double getCostoSubtotal(){
        double subtotal = 0;
        for( ServicioProveedor s: serviciosEvento){
            subtotal+=s.calcularCobro(this);
        }
        return subtotal; 
    }
        
    
}
