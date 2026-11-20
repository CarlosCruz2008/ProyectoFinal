
package Clases;


public enum UnidadCobro {
    
    POR_HORA("Por hora"),
    POR_EVENTO("Por evento"),
    POR_INVITADO("Por invitado");
    
    private final String texto;

    UnidadCobro(String texto) {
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
