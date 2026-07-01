package com.carteleracliente.desktop_client.infrastructure.adapter.in.ui;

import com.carteleracliente.desktop_client.domain.ClienteVista;
import com.carteleracliente.desktop_client.domain.DireccionVista;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class ClienteFormDialog extends JDialog {

    private final JTextField nombreField = new JTextField(20);
    private final JTextField apellidoField = new JTextField(20);
    private final JTextField emailField = new JTextField(20);
    private final JTextField telefonoField = new JTextField(20);
    private final DireccionTableModel direccionTableModel = new DireccionTableModel();
    private final JTable direccionTable = new JTable(direccionTableModel);

    private boolean confirmado = false;

    public ClienteFormDialog(Frame owner, String titulo, ClienteVista clienteExistente, boolean soloLectura) {
        super(owner, titulo, true);
        construirUI(soloLectura);
        if (clienteExistente != null) {
            cargarDatos(clienteExistente);
        }
        setLocationRelativeTo(owner);
    }

    private void construirUI(boolean soloLectura) {
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        agregarCampo(formPanel, gbc, 0, "Nombre:", nombreField);
        agregarCampo(formPanel, gbc, 1, "Apellido:", apellidoField);
        agregarCampo(formPanel, gbc, 2, "Email:", emailField);
        agregarCampo(formPanel, gbc, 3, "Telefono:", telefonoField);

        JPanel direccionesPanel = new JPanel(new BorderLayout(5, 5));
        direccionesPanel.setBorder(BorderFactory.createTitledBorder("Direcciones"));
        direccionesPanel.add(new JScrollPane(direccionTable), BorderLayout.CENTER);

        if (!soloLectura) {
            JPanel direccionBotones = new JPanel(new FlowLayout(FlowLayout.LEFT));
            JButton agregarDireccionBtn = new JButton("Agregar direccion");
            JButton eliminarDireccionBtn = new JButton("Eliminar direccion");
            agregarDireccionBtn.addActionListener(e -> direccionTableModel.agregarVacia());
            eliminarDireccionBtn.addActionListener(e -> {
                int fila = direccionTable.getSelectedRow();
                if (fila >= 0) direccionTableModel.eliminarFila(fila);
            });
            direccionBotones.add(agregarDireccionBtn);
            direccionBotones.add(eliminarDireccionBtn);
            direccionesPanel.add(direccionBotones, BorderLayout.SOUTH);
        }

        JPanel botonesPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        if (!soloLectura) {
            JButton guardarBtn = new JButton("Guardar");
            guardarBtn.addActionListener(e -> {
                confirmado = true;
                setVisible(false);
            });
            botonesPanel.add(guardarBtn);
        }
        JButton cerrarBtn = new JButton(soloLectura ? "Cerrar" : "Cancelar");
        cerrarBtn.addActionListener(e -> setVisible(false));
        botonesPanel.add(cerrarBtn);

        if (soloLectura) {
            nombreField.setEditable(false);
            apellidoField.setEditable(false);
            emailField.setEditable(false);
            telefonoField.setEditable(false);
        }

        add(formPanel, BorderLayout.NORTH);
        add(direccionesPanel, BorderLayout.CENTER);
        add(botonesPanel, BorderLayout.SOUTH);

        setSize(560, 480);
    }

    private void agregarCampo(JPanel panel, GridBagConstraints gbc, int fila, String etiqueta, JComponent campo) {
        gbc.gridx = 0; gbc.gridy = fila; gbc.weightx = 0;
        panel.add(new JLabel(etiqueta), gbc);
        gbc.gridx = 1; gbc.weightx = 1;
        panel.add(campo, gbc);
    }

    private void cargarDatos(ClienteVista cliente) {
        nombreField.setText(cliente.nombre());
        apellidoField.setText(cliente.apellido());
        emailField.setText(cliente.email());
        telefonoField.setText(cliente.telefono());
        direccionTableModel.setDirecciones(cliente.direcciones());
    }

    public boolean isConfirmado() {
        return confirmado;
    }


    public ClienteVista construirClienteVista(Long idExistente) {
        List<DireccionVista> direcciones = direccionTableModel.getDirecciones();
        return new ClienteVista(idExistente, nombreField.getText().trim(), apellidoField.getText().trim(),
                emailField.getText().trim(), telefonoField.getText().trim(), LocalDate.now(), direcciones);
    }
}
