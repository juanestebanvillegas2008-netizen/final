package vista;

import javax.swing.table.AbstractTableModel;

import modelo.Predio;

/** Adapta el arreglo de predios a la JTable. */
public class ModeloTablaPredios extends AbstractTableModel {

    private static final String[] COLUMNAS = {"#", "NPN", "Municipio", "Dirección", "Ficha"};

    private Predio[] predios = new Predio[0];

    public void setPredios(Predio[] predios) {
        this.predios = predios;
        fireTableDataChanged();
    }

    @Override public int getRowCount()    { return predios.length; }
    @Override public int getColumnCount() { return COLUMNAS.length; }
    @Override public String getColumnName(int columna) { return COLUMNAS[columna]; }

    @Override
    public Object getValueAt(int fila, int columna) {
        Predio p = predios[fila];
        return switch (columna) {
            case 0 -> fila + 1;
            case 1 -> p.getNpn();
            case 2 -> p.getMunicipio();
            case 3 -> p.getDireccion();
            default -> p.getFicha();
        };
    }
}