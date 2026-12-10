package com.shpp;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static com.shpp.Constants.OVERLOAD;
import static com.shpp.Constants.PATTERN;

public class TableGenerator {

    public TableGenerator() {
        // empty constructor
    }

    public StringBuilder getTable(Config config) {
        new Validation(config);
        var listNumbers = getListNumbers(config);
        return new StringBuilder()
                .append(addHeader(config, listNumbers))
                .append(addBody(config, listNumbers));
    }

    public String addBody(Config config, List<BigDecimal> listNumbers) {
        var builder = new StringBuilder("\n");
        listNumbers.forEach(row -> {
            var number = new Validation(config).isNumberOverloadMemoryByType(
                    row, config.type()) ? OVERLOAD : row;
            builder.append(String.format(PATTERN, number));
            listNumbers.forEach(col -> {
                var multiply = new Validation(config).isNumberOverloadMemoryByType(
                        row.multiply(col), config.type()) ? OVERLOAD : row.multiply(col);
                builder.append(String.format(PATTERN, multiply));
            });
            builder.append("\n");
        });
        return builder.toString();
    }

    public String addHeader(Config config, List<BigDecimal> listNumbers) {
        var builder = new StringBuilder("\n");
        builder.append(config.greeting()).append(" ")
                .append(config.user()).append("\n")
                .append(String.format(PATTERN, config.type()));
        listNumbers.forEach(num -> builder.append(String.format(PATTERN, num)));
        return builder.toString();
    }

    public List<BigDecimal> getListNumbers(Config config) {
        var listNumbers = new ArrayList<BigDecimal>();
        for (var i = config.min(); i.compareTo(config.max()) <= 0 ; i = i.add(config.inc())) {
            listNumbers.add(i);
        }
        return listNumbers;
    }

}
