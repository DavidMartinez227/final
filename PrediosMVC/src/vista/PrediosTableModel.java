package vista;

import javax.swing.table.AbstractTableModel;
import modelo.Predio;

/** Adapta el arreglo de predios a la JTable (la primera columna es el número de fila). */
public class PrediosTableModel extends AbstractTableModel {

    private static final String[] TITULOS = {"#", "NPN", "Municipio", "Dirección", "Ficha"};

    private Predio[] predios = new Predio[0];

    public void setPredios(Predio[] predios) {
        this.predios = predios;
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() {
        return predios.length;
    }

    @Override
    public int getColumnCount() {
        return TITULOS.length;
    }

    @Override
    public String getColumnName(int columna) {
        return TITULOS[columna];
    }

    @Override
    public Object getValueAt(int fila, int columna) {
        Predio predio = predios[fila];
        switch (columna) {
            case 0:
                return fila + 1;
            case 1:
                return predio.getNpn();
            case 2:
                return predio.getMunicipio();
            case 3:
                return predio.getDireccion();
            default:
                return predio.getFicha();
        }
    }
}
