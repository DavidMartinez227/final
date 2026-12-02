package vista;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.border.EmptyBorder;
import modelo.Columna;
import modelo.Predio;
import modelo.Rango;

/** Vista: ventana con el selector de columna, el criterio, el tiempo y la tabla. */
public class VistaPredios extends JFrame {

    private final JComboBox<Columna> selectorColumna = new JComboBox<>(Columna.values());
    private final JTextField campoCriterio = new JTextField(25);
    private final JButton botonBuscar = new JButton("Buscar");
    private final JLabel etiquetaTiempo = new JLabel("00:00:00.000");
    private final JLabel etiquetaResultado = new JLabel(" ");
    private final PrediosTableModel modeloTabla = new PrediosTableModel();
    private final JTable tabla = new JTable(modeloTabla);

    public VistaPredios() {
        super("Ordenamiento Predios");
        construirInterfaz();
    }

    private void construirInterfaz() {
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel barra = new JPanel(new BorderLayout(10, 0));
        barra.setBorder(new EmptyBorder(8, 8, 8, 8));
        etiquetaTiempo.setFont(etiquetaTiempo.getFont().deriveFont(Font.BOLD, 14f));

        JPanel izquierda = new JPanel();
        izquierda.add(new JLabel("Columna:"));
        izquierda.add(selectorColumna);
        izquierda.add(etiquetaTiempo);
        barra.add(izquierda, BorderLayout.WEST);

        JPanel derecha = new JPanel(new BorderLayout(6, 0));
        derecha.add(campoCriterio, BorderLayout.CENTER);
        derecha.add(botonBuscar, BorderLayout.EAST);
        barra.add(derecha, BorderLayout.CENTER);

        tabla.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
        tabla.getColumnModel().getColumn(0).setPreferredWidth(60);
        tabla.getColumnModel().getColumn(1).setPreferredWidth(240);
        tabla.getColumnModel().getColumn(2).setPreferredWidth(120);
        tabla.getColumnModel().getColumn(3).setPreferredWidth(320);
        tabla.getColumnModel().getColumn(4).setPreferredWidth(100);

        etiquetaResultado.setBorder(new EmptyBorder(4, 8, 4, 8));

        add(barra, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(etiquetaResultado, BorderLayout.SOUTH);

        setPreferredSize(new Dimension(1000, 650));
        pack();
        setLocationRelativeTo(null);
    }

    /** Registra la acción de buscar (botón o tecla Enter en el campo de texto). */
    public void setAccionBuscar(ActionListener accion) {
        botonBuscar.addActionListener(accion);
        campoCriterio.addActionListener(accion);
    }

    public Columna getColumnaSeleccionada() {
        return (Columna) selectorColumna.getSelectedItem();
    }

    public String getCriterio() {
        return campoCriterio.getText().trim();
    }

    public void mostrarPredios(Predio[] predios) {
        modeloTabla.setPredios(predios);
    }

    public void mostrarTiempo(String tiempo) {
        etiquetaTiempo.setText(tiempo);
    }

    /** Selecciona en la tabla las filas encontradas y se desplaza hasta la primera. */
    public void mostrarResultado(Rango rango) {
        tabla.clearSelection();
        if (rango.estaVacio()) {
            etiquetaResultado.setText("Sin resultados");
            return;
        }
        tabla.setRowSelectionInterval(rango.getInicio(), rango.getFin());
        tabla.scrollRectToVisible(tabla.getCellRect(rango.getInicio(), 0, true));
        etiquetaResultado.setText(rango.cantidad() + " filas encontradas");
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
}
