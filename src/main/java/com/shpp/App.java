package com.shpp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.List;

public class App {

    private static final Logger LOG = LoggerFactory.getLogger(App.class);

    static void main() {

        var config = Reader.getConfig();
        List<BigDecimal> numbers = Generator.getNumbers(config);

        var builder = new StringBuilder();
        Generator.getTitle(builder, config, numbers);
        Generator.getBody(builder, config, numbers);

        if (LOG.isInfoEnabled()) {
            LOG.info(builder.toString());
        }
    }

}
