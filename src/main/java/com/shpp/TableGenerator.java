package com.shpp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static com.shpp.Constants.OVER_LIMIT;
import static com.shpp.Constants.PATTERN;

public class TableGenerator {


    private static final Logger LOG = LoggerFactory.getLogger(TableGenerator.class);

    public TableGenerator(Config config) {

        if (LOG.isInfoEnabled()) {
            LOG.info(getTable(config).toString());
        }
    }

    private StringBuilder getTable(Config config) {
        var listNumbers = getListNumbers(config);
        var builder = new StringBuilder("\n");
        return builder.append(config.greeting()).append(" ").append(config.user()).append("\n")
                .append(addHeader(config, listNumbers)).append(addBody(config, listNumbers));
    }

    private String addBody(Config config, List<BigDecimal> listNumbers) {
        var builder = new StringBuilder("\n");
        listNumbers.forEach(row -> {
            builder.append(String.format(PATTERN, row));
            listNumbers.forEach(col -> {
                var multiply = new Validation(config).isNumberOverloadMemoryByType(
                        row.multiply(col), config.type()) ? OVER_LIMIT : row.multiply(col);
                builder.append(String.format(PATTERN, multiply));
            });
            builder.append("\n");
        });
        return builder.toString();
    }

    private String addHeader(Config config, List<BigDecimal> listNumbers) {
        var res = new StringBuilder(String.format(PATTERN, config.type()));
        listNumbers.forEach(num -> res.append(String.format(PATTERN, num)));
        return res.toString();
    }

    private List<BigDecimal> getListNumbers(Config config) {
        var listNumbers = new ArrayList<BigDecimal>();
        for (var i = config.min(); i.compareTo(config.max()) <= 0 ; i = i.add(config.inc())) {
            listNumbers.add(i);
        }
        return listNumbers;
    }

}
