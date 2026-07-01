package com.carteleracliente.desktop_client.infrastructure.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class AppConfig {

    private final String backendApiUrl;

    public AppConfig() {
        Properties props = new Properties();
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("application.properties")) {
            if (in != null) props.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("No se pudo leer application.properties", e);
        }
        String envUrl = System.getenv("BACKEND_API_URL");
        this.backendApiUrl = envUrl != null && !envUrl.isBlank()
                ? envUrl
                : props.getProperty("backend.api.url", "http://localhost:8080/api/clientes");
    }

    public String getBackendApiUrl() {
        return backendApiUrl;
    }
}
