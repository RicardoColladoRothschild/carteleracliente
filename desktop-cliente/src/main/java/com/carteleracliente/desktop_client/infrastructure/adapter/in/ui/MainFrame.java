package com.carteleracliente.desktop_client.infrastructure.adapter.in.ui;

import com.carteleracliente.desktop_client.domain.ClienteVista;
import com.carteleracliente.desktop_client.service.ClienteUiService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private static final Logger log = LoggerFactory.getLogger(MainFrame.class);

    private final ClienteUiService clienteUiService;
    private final ClienteTableModel tableModel = new ClienteTableModel();
    private final JTable tabla = new JTable(tableModel);

    public MainFrame(ClienteUiService clienteUiService) {
        super("Cartelera Cliente");
        this.clienteUiService = clienteUiService;
        construirUI();
        cargarClientes();
    }

    private void construirUI() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        JPanel botonesPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        JButton agregarBtn = new JButton("Agregar cliente");
        JButton verBtn = new JButton("Ver cliente");
        JButton modificarBtn = new JButton("Modificar cliente");
        JButton eliminarBtn = new JButton("Eliminar cliente");
        JButton refrescarBtn = new JButton("Refrescar");

        agregarBtn.addActionListener(e -> agregarCliente());
        verBtn.addActionListener(e -> verCliente());
        modificarBtn.addActionListener(e -> modificarCliente());
        eliminarBtn.addActionListener(e -> eliminarCliente());
        refrescarBtn.addActionListener(e -> cargarClientes());

        botonesPanel.add(agregarBtn);
        botonesPanel.add(verBtn);
        botonesPanel.add(modificarBtn);
        botonesPanel.add(eliminarBtn);
        botonesPanel.add(refrescarBtn);

        add(botonesPanel, BorderLayout.NORTH);
    }

    private void cargarClientes() {
        try {
            tableModel.setClientes(clienteUiService.listar());
        } catch (Exception ex) {
            log.error("Error al cargar clientes", ex);
            mostrarError("No se pudo conectar con el backend. Verifica que este corriendo.");
        }
    }

    private ClienteVista obtenerSeleccionado() {
        int fila = tabla.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(this, "Selecciona un cliente primero.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        return tableModel.getClienteEn(fila);
    }

    private void agregarCliente() {
        ClienteFormDialog dialog = new ClienteFormDialog(this, "Agregar cliente", null, false);
        dialog.setVisible(true);
        if (dialog.isConfirmado()) {
            try {
                clienteUiService.crear(dialog.construirClienteVista(null));
                cargarClientes();
            } catch (Exception ex) {
                log.error("Error al crear cliente", ex);
                mostrarError("No se pudo crear el cliente: " + ex.getMessage());
            }
        }
    }

    private void verCliente() {
        ClienteVista seleccionado = obtenerSeleccionado();
        if (seleccionado == null) return;
        ClienteVista actualizado = clienteUiService.obtener(seleccionado.id());
        new ClienteFormDialog(this, "Ver cliente", actualizado, true).setVisible(true);
    }

    private void modificarCliente() {
        ClienteVista seleccionado = obtenerSeleccionado();
        if (seleccionado == null) return;
        ClienteVista actualizado = clienteUiService.obtener(seleccionado.id());
        ClienteFormDialog dialog = new ClienteFormDialog(this, "Modificar cliente", actualizado, false);
        dialog.setVisible(true);
        if (dialog.isConfirmado()) {
            try {
                clienteUiService.actualizar(seleccionado.id(), dialog.construirClienteVista(seleccionado.id()));
                cargarClientes();
            } catch (Exception ex) {
                log.error("Error al actualizar cliente", ex);
                mostrarError("No se pudo actualizar el cliente: " + ex.getMessage());
            }
        }
    }

    private void eliminarCliente() {
        ClienteVista seleccionado = obtenerSeleccionado();
        if (seleccionado == null) return;
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "¿Eliminar a " + seleccionado.nombreCompleto() + "?", "Confirmar",
                JOptionPane.YES_NO_OPTION);
        if (confirmacion == JOptionPane.YES_OPTION) {
            try {
                clienteUiService.eliminar(seleccionado.id());
                cargarClientes();
            } catch (Exception ex) {
                log.error("Error al eliminar cliente", ex);
                mostrarError("No se pudo eliminar el cliente: " + ex.getMessage());
            }
        }
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
