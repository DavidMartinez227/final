package modelo;

import java.util.Comparator;
import java.util.List;

/** Modelo: guarda la lista de predios y ofrece ordenar y buscar. */
public class ModeloPredios {

    private final Predio[] predios;
    private final Ordenador ordenador = new Ordenador();
    private final BuscadorBinario buscador = new BuscadorBinario();

    public ModeloPredios(List<Predio> lista) {
        this.predios = lista.toArray(new Predio[0]);
    }

    public Predio[] getPredios() {
        return predios;
    }

    public void ordenarPor(Columna columna) {
        Comparator<Predio> comparador =
                Comparator.comparing(p -> p.valorDe(columna), String.CASE_INSENSITIVE_ORDER);
        ordenador.ordenar(predios, comparador);
    }

    /** Ordena por la columna y luego busca (binaria) todas las filas que empiezan con el criterio. */
    public Rango ordenarYBuscar(Columna columna, String criterio) {
        ordenarPor(columna);
        return buscador.buscarPorPrefijo(predios, columna, criterio);
    }
}
