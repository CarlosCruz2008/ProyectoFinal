
package Clases;

import java.io.Serializable;


public class ServicioProveedor implements Serializable{
    private String descripcion; 
    private CategoriaServicio categoria;  //enum
    private double costoUnitario; 
    private UnidadCobro unidadCobro; //enum 
    private boolean activo; 

   

    
    public ServicioProveedor(String descripcion, CategoriaServicio categoria, double costoUnitario, UnidadCobro unidadCobro){
        this.categoria= categoria; 
        this.descripcion= descripcion; 
        this.unidadCobro= unidadCobro;
        setCostoUnitario(costoUnitario);
        this.activo= true; 
    }
    
    public double calcularCobro(Evento evento){

        if(unidadCobro !=null && evento != null){
        switch (unidadCobro) {
            case POR_HORA:
                return costoUnitario * evento.getDuracionHorasEvento();
                
            case POR_EVENTO:
                return costoUnitario;
                
            case POR_INVITADO:
                return costoUnitario * evento.getCantidadInvitados();
        }
        }
        return 0;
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
        if (costoUnitario>0){
        this.costoUnitario = costoUnitario;
        }
    }

    public UnidadCobro getUnidadCobro() {
        return unidadCobro;
    }

    public void setUnidadCobro(UnidadCobro unidadCobro) {
        this.unidadCobro = unidadCobro;
    }
    
     public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    @Override
    public String toString() {
        return "ServicioProveedor{" +
                "descripcion= '" + descripcion + '\'' +
                ", categoria= " + categoria +
                ", costoUnitario =" + costoUnitario +
                ", unidadCobro =" + unidadCobro +
                ", activo= "+ activo+
                '}';
    }
 
}
