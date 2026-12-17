package com.shpp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Properties;

public class App {

    private static final Logger LOG = LoggerFactory.getLogger(App.class);


    public static void main(String[] args) {

        Properties properties = Reader.getProperties();
//        LOG.info(new TableGenerator().getTable(properties).toString());
    }

}
