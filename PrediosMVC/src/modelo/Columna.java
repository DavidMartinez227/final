package modelo;

/** Columnas del archivo de predios por las que se puede ordenar y buscar. */
public enum Columna {
    NPN("NPN"),
    MUNICIPIO("Municipio"),
    DIRECCION("Dirección"),
    FICHA("Ficha");

    private final String titulo;

    Columna(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    @Override
    public String toString() {
        return titulo;
    }
}
