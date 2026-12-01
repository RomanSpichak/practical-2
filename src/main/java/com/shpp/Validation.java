package com.shpp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Properties;

import static com.shpp.Constants.*;

public final class Validation {


    private static final Logger log = LoggerFactory.getLogger(Validation.class);

    private Validation() {
    }

    public static boolean isValidAppConfig(Properties appConfig) {

        try {
            Integer.parseInt(appConfig.getProperty(MIN_NUMBER));
            Integer.parseInt(appConfig.getProperty(MAX_NUMBER));
            Integer.parseInt(appConfig.getProperty(INCREMENT));
        } catch (NumberFormatException e) {
            log.error("Illegal number format of data, {}", e.getMessage());
            return false;
        }

        // to do

        return true;
    }

}
