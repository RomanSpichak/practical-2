package com.shpp;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import static com.shpp.Constants.OVERLOAD;
import static com.shpp.Constants.PATTERN;

public class TableGenerator {

    public StringBuilder getTable(Config config) {
        new Validation(config);
        List<BigDecimal> listNumbers = getListNumbers(config);
        return new StringBuilder()
                .append(addHeader(config, listNumbers))
                .append(addBody(config, listNumbers));
    }

    public String addBody(Config config, List<BigDecimal> listNumbers) {
        StringBuilder builder = new StringBuilder("\n");
        listNumbers.forEach(row -> {
            String number = new Validation(config).isNumberOverloadMemoryByType(
                    row, config.type()) ? OVERLOAD : String.valueOf(row);
            builder.append(String.format(PATTERN, number));
            listNumbers.forEach(col -> {
                String multiply = new Validation(config).isNumberOverloadMemoryByType(
                        row.multiply(col), config.type()) ? OVERLOAD : String.valueOf(row.multiply(col));
                builder.append(String.format(PATTERN, multiply));
            });
            builder.append("\n");
        });
        return builder.toString();
    }

    public String addHeader(Config config, List<BigDecimal> listNumbers) {
        StringBuilder builder = new StringBuilder("\n");
        builder.append(config.greeting()).append(" ")
                .append(config.user()).append("\n")
                .append(String.format(PATTERN, config.type()));
        listNumbers.forEach(num -> builder.append(String.format(PATTERN, num)));
        return builder.toString();
    }

    public List<BigDecimal> getListNumbers(Config config) {
        ArrayList<BigDecimal> listNumbers = new ArrayList<>();
        for (var i = config.min(); i.compareTo(config.max()) <= 0 ; i = i.add(config.inc())) {
            listNumbers.add(i);
        }
        return listNumbers;
    }

}
