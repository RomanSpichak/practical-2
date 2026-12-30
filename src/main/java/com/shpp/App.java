package com.shpp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Properties;



public class App {

    private static final Logger LOGGER = LoggerFactory.getLogger(App.class);

    static void main() {
         Properties properties = new Reader().getProperties();
         String table = new Generator(properties).getTable();
         LOGGER.info(table);
    }

}
