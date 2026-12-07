package com.shpp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static com.shpp.Constants.OVER_LIMIT;
import static com.shpp.Constants.PATTERN;

public class Generator {


    private static final Logger LOG = LoggerFactory.getLogger(Generator.class);

    public Generator(Config config) {

        if (LOG.isInfoEnabled()) {
            LOG.info(getTable(config).toString());
        }

    }

    private StringBuilder getTable(Config config) {
        List<BigDecimal> numbers = getListNumbers(config);
        var builder = new StringBuilder("\n");
        return builder.append(config.greeting()).append(" ").append(config.user()).append("\n")
                .append(addHeader(config, numbers)).append(addBody(config, numbers));
    }

    private String addBody(Config config, List<BigDecimal> numbers) {
        var builder = new StringBuilder("\n");
        numbers.forEach(row -> {
            builder.append(String.format(PATTERN, row));
            numbers.forEach(col -> {
                var multiply = new Validation().isOverMemoryLimit(
                        row.multiply(col), config.type()) ? OVER_LIMIT : row.multiply(col);
                builder.append(String.format(PATTERN, multiply));
            });
            builder.append("\n");
        });
        return builder.toString();
    }

    private String addHeader(Config config, List<BigDecimal> numbers) {
        var res = new StringBuilder(String.format(PATTERN, config.type()));
        numbers.forEach(num -> res.append(String.format(PATTERN, num)));
        return res.toString();
    }

    private List<BigDecimal> getListNumbers(Config config) {
        List<BigDecimal> list = new ArrayList<>();
        for (var i = config.min(); i.compareTo(config.max()) <= 0 ; i = i.add(config.inc())) {
            list.add(i);
        }
        return list;
    }

}
