package modelo;

/** Rango contiguo de filas [inicio, fin] que cumplen el criterio de búsqueda. */
public class Rango {

    public static final Rango VACIO = new Rango(-1, -1);

    private final int inicio;
    private final int fin;

    public Rango(int inicio, int fin) {
        this.inicio = inicio;
        this.fin = fin;
    }

    public int getInicio() {
        return inicio;
    }

    public int getFin() {
        return fin;
    }

    public boolean estaVacio() {
        return inicio < 0;
    }

    public int cantidad() {
        return estaVacio() ? 0 : fin - inicio + 1;
    }
}
