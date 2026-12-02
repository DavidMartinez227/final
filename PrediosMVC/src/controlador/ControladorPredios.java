package controlador;

import modelo.Columna;
import modelo.ModeloPredios;
import modelo.Rango;
import vista.VistaPredios;

/** Controlador: conecta la vista con el modelo y mide el tiempo de la búsqueda. */
public class ControladorPredios {

    private final ModeloPredios modelo;
    private final VistaPredios vista;

    public ControladorPredios(ModeloPredios modelo, VistaPredios vista) {
        this.modelo = modelo;
        this.vista = vista;
        this.vista.setAccionBuscar(evento -> buscar());
        this.vista.mostrarPredios(modelo.getPredios());
    }

    public void iniciar() {
        vista.setVisible(true);
    }

    private void buscar() {
        String criterio = vista.getCriterio();
        if (criterio.isEmpty()) {
            vista.mostrarMensaje("Escriba el criterio de búsqueda.");
            return;
        }
        Columna columna = vista.getColumnaSeleccionada();

        long inicio = System.nanoTime();
        Rango rango = modelo.ordenarYBuscar(columna, criterio);
        long duracion = System.nanoTime() - inicio;

        vista.mostrarPredios(modelo.getPredios());
        vista.mostrarResultado(rango);
        vista.mostrarTiempo(formatearTiempo(duracion));
    }

    /** Formato hh:mm:ss.mmm */
    private String formatearTiempo(long nanosegundos) {
        long totalMs = nanosegundos / 1_000_000;
        long horas = totalMs / 3_600_000;
        long minutos = (totalMs / 60_000) % 60;
        long segundos = (totalMs / 1000) % 60;
        long milis = totalMs % 1000;
        return String.format("%02d:%02d:%02d.%03d", horas, minutos, segundos, milis);
    }
}
