package com.shpp;

import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.Properties;


public class Reader {

    private Reader() {
    }

    public static Properties getProperties() {
        Properties properties = new Properties();
        String appProps = "application.properties";
        java.io.File external = new java.io.File(appProps);
        if (external.exists()) {
            try (FileReader reader = new FileReader(external, StandardCharsets.UTF_8)) {
                properties.load(reader);
                return properties;
            } catch (IOException e) {
                throw new RuntimeException("Not found external properties file", e);
            }
        }
        InputStream internal = App.class.getClassLoader().getResourceAsStream(appProps);
        if (internal != null) {
            try (InputStreamReader reader = new InputStreamReader(internal, StandardCharsets.UTF_8)) {
                properties.load(reader);
            } catch (IOException e) {
                throw new RuntimeException("Not found internal properties file", e);
            }
        }
        return properties;
    }


}
