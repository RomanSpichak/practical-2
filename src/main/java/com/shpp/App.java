package com.shpp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class App {

    private static final Logger LOG = LoggerFactory.getLogger(App.class);


    public static void main(String[] args) {

        Config config = Reader.getConfig(Reader.getProperties());
        LOG.info(new TableGenerator().getTable(config).toString());
    }

}
