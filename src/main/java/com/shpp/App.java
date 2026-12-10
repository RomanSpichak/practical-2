package com.shpp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class App {

    private static final Logger LOG = LoggerFactory.getLogger(App.class);

    static void main() {

        var config = Reader.getConfig(Reader.getProperties());
        if (LOG.isInfoEnabled()) {
            LOG.info(new TableGenerator().getTable(config).toString());
        }

    }

}
