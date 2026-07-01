package com.carteleracliente.desktop_client.infrastructure.adapter.in.ui;

import com.carteleracliente.desktop_client.domain.DireccionVista;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class DireccionTableModel extends AbstractTableModel {

    private final String[] columnas = {"Calle", "Ciudad", "Provincia", "Cod. Postal", "Pais", "Principal"};
    private final List<DireccionVista> direcciones = new ArrayList<>();

    public void setDirecciones(List<DireccionVista> direcciones) {
        this.direcciones.clear();
        if (direcciones != null) this.direcciones.addAll(direcciones);
        fireTableDataChanged();
    }

    public List<DireccionVista> getDirecciones() {
        return direcciones;
    }

    public void agregarVacia() {
        direcciones.add(new DireccionVista(null, "", "", "", "", "", direcciones.isEmpty()));
        fireTableRowsInserted(direcciones.size() - 1, direcciones.size() - 1);
    }

    public void eliminarFila(int fila) {
        direcciones.remove(fila);
        fireTableRowsDeleted(fila, fila);
    }

    @Override
    public int getRowCount() { return direcciones.size(); }

    @Override
    public int getColumnCount() { return columnas.length; }

    @Override
    public String getColumnName(int column) { return columnas[column]; }

    @Override
    public Class<?> getColumnClass(int columnIndex) {
        return columnIndex == 5 ? Boolean.class : String.class;
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) { return true; }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        DireccionVista d = direcciones.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> d.calle();
            case 1 -> d.ciudad();
            case 2 -> d.provincia();
            case 3 -> d.codigoPostal();
            case 4 -> d.pais();
            case 5 -> d.principal();
            default -> "";
        };
    }

    @Override
    public void setValueAt(Object value, int rowIndex, int columnIndex) {
        DireccionVista actual = direcciones.get(rowIndex);
        DireccionVista actualizada = switch (columnIndex) {
            case 0 -> new DireccionVista(actual.id(), (String) value, actual.ciudad(), actual.provincia(), actual.codigoPostal(), actual.pais(), actual.principal());
            case 1 -> new DireccionVista(actual.id(), actual.calle(), (String) value, actual.provincia(), actual.codigoPostal(), actual.pais(), actual.principal());
            case 2 -> new DireccionVista(actual.id(), actual.calle(), actual.ciudad(), (String) value, actual.codigoPostal(), actual.pais(), actual.principal());
            case 3 -> new DireccionVista(actual.id(), actual.calle(), actual.ciudad(), actual.provincia(), (String) value, actual.pais(), actual.principal());
            case 4 -> new DireccionVista(actual.id(), actual.calle(), actual.ciudad(), actual.provincia(), actual.codigoPostal(), (String) value, actual.principal());
            case 5 -> new DireccionVista(actual.id(), actual.calle(), actual.ciudad(), actual.provincia(), actual.codigoPostal(), actual.pais(), (Boolean) value);
            default -> actual;
        };
        direcciones.set(rowIndex, actualizada);
        fireTableCellUpdated(rowIndex, columnIndex);
    }
}