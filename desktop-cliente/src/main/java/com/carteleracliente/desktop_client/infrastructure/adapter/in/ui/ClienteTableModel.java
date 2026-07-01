package com.carteleracliente.desktop_client.infrastructure.adapter.in.ui;

import com.carteleracliente.desktop_client.domain.ClienteVista;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class ClienteTableModel extends AbstractTableModel {

    private final String[] columnas = {"ID", "Nombre", "Apellido", "Email", "Telefono", "# Direcciones"};
    private List<ClienteVista> clientes = new ArrayList<>();

    public void setClientes(List<ClienteVista> clientes) {
        this.clientes = clientes;
        fireTableDataChanged();
    }

    public ClienteVista getClienteEn(int fila) {
        return clientes.get(fila);
    }

    @Override
    public int getRowCount() { return clientes.size(); }

    @Override
    public int getColumnCount() { return columnas.length; }

    @Override
    public String getColumnName(int column) { return columnas[column]; }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ClienteVista c = clientes.get(rowIndex);
        return switch (columnIndex) {
            case 0 -> c.id();
            case 1 -> c.nombre();
            case 2 -> c.apellido();
            case 3 -> c.email();
            case 4 -> c.telefono();
            case 5 -> c.direcciones().size();
            default -> "";
        };
    }
}