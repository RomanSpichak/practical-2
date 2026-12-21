package com.shpp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Properties;


public class Reader {

    private static final Logger LOGGER = LoggerFactory.getLogger(Reader.class);

    private final Properties properties = new Properties();


    public Reader() {
        readAndLoadProperties();
    }

    private void readAndLoadProperties() {
        String appProps = "application.properties";
        java.io.File external = new java.io.File(appProps);
        InputStream internal = App.class.getClassLoader().getResourceAsStream(appProps);
        if (external.exists()) {
            externalProperties(external, properties);
        } else if (internal != null) {
            internalProperties(internal, properties);
        }
    }

    private void externalProperties(File external, Properties properties) {
        try (FileReader reader = new FileReader(external, StandardCharsets.UTF_8)) {
            properties.load(reader);
        } catch (IOException e) {
            LOGGER.info("Fail loading external properties");
            throw new RuntimeException("Not found external properties file", e);
        }
    }

    private void internalProperties(InputStream internal, Properties properties) {
        try (InputStreamReader reader = new InputStreamReader(internal, StandardCharsets.UTF_8)) {
            properties.load(reader);
        } catch (IOException e) {
            LOGGER.info("Fail loading internal properties");
            throw new RuntimeException("Not found internal properties file", e);
        }
    }

    public Properties getProperties() {
        return properties;
    }

    @Override
    public String toString() {
        return properties.toString();
    }

}
