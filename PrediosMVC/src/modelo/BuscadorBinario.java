package modelo;

/**
 * Búsqueda binaria sobre una lista ya ordenada por la columna elegida.
 * El criterio puede ser parcial (prefijo): se encuentra la primera fila que
 * lo cumple y luego se recorren las filas contiguas que también lo cumplen.
 */
public class BuscadorBinario {

    public Rango buscarPorPrefijo(Predio[] datos, Columna columna, String prefijo) {
        int primero = primeraPosicionNoMenor(datos, columna, prefijo);
        if (primero >= datos.length || !empiezaCon(datos[primero], columna, prefijo)) {
            return Rango.VACIO;
        }
        int ultimo = primero;
        while (ultimo + 1 < datos.length && empiezaCon(datos[ultimo + 1], columna, prefijo)) {
            ultimo++;
        }
        return new Rango(primero, ultimo);
    }

    /** Búsqueda binaria: primera posición cuyo valor es mayor o igual al prefijo. */
    private int primeraPosicionNoMenor(Predio[] datos, Columna columna, String prefijo) {
        int bajo = 0;
        int alto = datos.length;
        while (bajo < alto) {
            int medio = (bajo + alto) >>> 1;
            String valor = datos[medio].valorDe(columna);
            if (String.CASE_INSENSITIVE_ORDER.compare(valor, prefijo) < 0) {
                bajo = medio + 1;
            } else {
                alto = medio;
            }
        }
        return bajo;
    }

    private boolean empiezaCon(Predio predio, Columna columna, String prefijo) {
        return predio.valorDe(columna).regionMatches(true, 0, prefijo, 0, prefijo.length());
    }
}
