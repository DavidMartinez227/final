package modelo;

import java.util.Comparator;

/** Ordenamiento por Mezcla (Merge Sort) recursivo: O(n log n) siempre. */
public class Ordenador {

    public void ordenar(Predio[] datos, Comparator<Predio> comparador) {
        Predio[] auxiliar = new Predio[datos.length];
        ordenar(datos, auxiliar, 0, datos.length - 1, comparador);
    }

    private void ordenar(Predio[] datos, Predio[] auxiliar, int inicio, int fin,
                         Comparator<Predio> comparador) {
        if (inicio >= fin) {
            return; // caso base: 0 o 1 elemento
        }
        int medio = (inicio + fin) >>> 1;
        ordenar(datos, auxiliar, inicio, medio, comparador);
        ordenar(datos, auxiliar, medio + 1, fin, comparador);
        mezclar(datos, auxiliar, inicio, medio, fin, comparador);
    }

    private void mezclar(Predio[] datos, Predio[] auxiliar, int inicio, int medio, int fin,
                         Comparator<Predio> comparador) {
        System.arraycopy(datos, inicio, auxiliar, inicio, fin - inicio + 1);
        int izquierda = inicio;
        int derecha = medio + 1;
        for (int k = inicio; k <= fin; k++) {
            if (izquierda > medio) {
                datos[k] = auxiliar[derecha++];
            } else if (derecha > fin) {
                datos[k] = auxiliar[izquierda++];
            } else if (comparador.compare(auxiliar[derecha], auxiliar[izquierda]) < 0) {
                datos[k] = auxiliar[derecha++];
            } else {
                datos[k] = auxiliar[izquierda++];
            }
        }
    }
}
