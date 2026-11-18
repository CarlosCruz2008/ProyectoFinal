
package Clases;

public enum CategoriaServicio {
    ALIMENTACION("Alimentación"),
    MOBILIARIO("Mobiliario"),
    DECORACION("Decoración"),
    SONIDO_LUCES("Sonido y luces"),
    FOTOGRAFIA("Fotografía"),
    TRANSPORTE("Transporte"),
    SEGURIDAD("Seguridad"),
    OTRO("Otro");

    private final String texto;

    CategoriaServicio(String texto) {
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
