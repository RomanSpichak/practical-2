package com.shpp;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.Properties;

import static com.shpp.Constants.*;

public class Reader {


    private Reader() {
    }

    private static final Logger LOG = LoggerFactory.getLogger(Reader.class);

    private static Properties readAppProps() {

        Properties properties = new Properties();
        java.io.File external = new java.io.File(APP_PROPS);
        if (external.exists()) {
            try (java.io.Reader reader = new FileReader(external, StandardCharsets.UTF_8)) {
                properties.load(reader);
                return properties;
            } catch (IOException e) {
                LOG.error("Error - mistake at reading external file", e);
            }
        } else {
            InputStream internal = App.class.getClassLoader().getResourceAsStream(APP_PROPS);
            if (internal != null) {
                try (java.io.Reader reader = new InputStreamReader(internal, StandardCharsets.UTF_8)) {
                    properties.load(reader);
                } catch (Exception e) {
                    LOG.error("Error - mistake at reading internal file", e);
                }
            }
        }
        return properties;

    }

    public static Config getConfig() {
        Properties properties = readAppProps();
        return new Config(
                properties.getProperty(GREETING),
                properties.getProperty(USER_NAME),
                new BigDecimal(properties.getProperty(MIN_NUMBER)),
                new BigDecimal(properties.getProperty(MAX_NUMBER)),
                new BigDecimal(properties.getProperty(INCREMENT)),
                System.getProperty(TYPE, DEFAULT_TYPE),
                getWide(new BigDecimal(properties.getProperty(MAX_NUMBER)))

        );
    }

    private static String getWide(BigDecimal max) {
        return "%" + (max.multiply(max).toString().length() + PADDING) + "s";
    }

}

