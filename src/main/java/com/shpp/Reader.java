package com.shpp;


import java.io.*;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.util.Properties;

import static com.shpp.Constants.*;

public class Reader {

    private Reader() {
    }


    public static Config getConfig() {
        var properties = new Properties();
        java.io.File external = new java.io.File(APP_PROPS);
        if (external.exists()) {
            try (java.io.Reader reader = new FileReader(external, StandardCharsets.UTF_8)) {
                properties.load(reader);
                return getRecord(properties);
            } catch (IOException e) {
                throw new RuntimeException("Not found external properties file", e);
            }
        }
        InputStream internal = App.class.getClassLoader().getResourceAsStream(APP_PROPS);
        if (internal != null) {
            try (java.io.Reader reader = new InputStreamReader(internal, StandardCharsets.UTF_8)) {
                properties.load(reader);
            } catch (IOException e) {
                throw new RuntimeException("Not found internal properties file", e);
            }
        }
        if (properties.isEmpty()) {
            throw new NullPointerException("Not found external and internal properties file");
        }
        return getRecord(properties);
    }

    private static Config getRecord(Properties properties) {
        if (properties.isEmpty()) {
            throw new NullPointerException("Properties is empty, impossible create Config");
        }
        return new Config(
                properties.getProperty(GREETING),
                properties.getProperty(USER_NAME),
                new BigDecimal(properties.getProperty(MIN_NUMBER)),
                new BigDecimal(properties.getProperty(MAX_NUMBER)),
                new BigDecimal(properties.getProperty(INCREMENT)),
                System.getProperty(TYPE, DEFAULT_TYPE));
    }

}

