package com.carteleracliente.desktop_client.infrastructure.adapter.in.ui;

import com.carteleracliente.desktop_client.infrastructure.adapter.out.client.ClienteApiAdapter;
import com.carteleracliente.desktop_client.service.ClienteUiService;
import com.formdev.flatlaf.FlatLightLaf;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.carteleracliente.desktop_client.infrastructure.config.*;
import javax.swing.*;

public class Main {

    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        FlatLightLaf.setup();

        AppConfig config = new AppConfig();
        log.info("Iniciando Cartelera Cliente. Backend URL: {}", config.getBackendApiUrl());

        ClienteApiAdapter clienteApiAdapter = new ClienteApiAdapter(config.getBackendApiUrl());
        ClienteUiService clienteUiService = new ClienteUiService(clienteApiAdapter);

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame(clienteUiService);
            frame.setVisible(true);
        });
    }
}
