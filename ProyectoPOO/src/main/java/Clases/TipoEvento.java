
package Clases;


public enum TipoEvento {
    BODA("Boda"),
    CUMPLEANOS("Cumpleaños"),
    QUINCEANOS("Quince años"),
    CORPORATIVO("Evento Corporativo"),
    GRADUACION("Graduación");

    private final String texto;

    TipoEvento(String texto) {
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
