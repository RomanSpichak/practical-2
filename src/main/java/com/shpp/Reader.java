package com.shpp;

import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

import static com.shpp.Constants.*;

public class Reader {

    private Reader() {
    }

    public static Properties getProperties() {
        Properties properties = new Properties();
        java.io.File external = new java.io.File(APP_PROPS);
        if (external.exists()) {
            try (FileReader reader = new FileReader(external, StandardCharsets.UTF_8)) {
                properties.load(reader);
                return properties;
            } catch (IOException e) {
                throw new RuntimeException("Not found external properties file", e);
            }
        }
        InputStream internal = App.class.getClassLoader().getResourceAsStream(APP_PROPS);
        if (internal != null) {
            try (InputStreamReader reader = new InputStreamReader(internal, StandardCharsets.UTF_8)) {
                properties.load(reader);
            } catch (IOException e) {
                throw new RuntimeException("Not found internal properties file", e);
            }
        }
        return properties;
    }

    public static Config getConfig(Properties properties) {
        if (properties == null) {
            throw new NullPointerException("Properties is null, impossible create Config");
        }
        return new Config(
                properties.getProperty(GREETING),
                properties.getProperty(USER_NAME),
                new BigDecimal(properties.getProperty(MIN_NUMBER)),
                new BigDecimal(properties.getProperty(MAX_NUMBER)),
                new BigDecimal(properties.getProperty(INCREMENT)),
                System.getProperty(TYPE, DEFAULT_TYPE)
        );
    }

}
