
package Clases;


public enum EstadoEvento {
    COTIZADO("Cotizado"),
    CONFIRMADO("Confirmado"),
    REALIZADO("Realizado"),
    CANCELADO("Cancelado"),
    PENDIENTE("Pendiente");

    private final String texto;

    EstadoEvento(String texto) {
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
