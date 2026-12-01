package com.shpp;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import static com.shpp.Constants.*;


public final class Table {

    private Table() {
    }

    public static StringBuilder getTable(Properties appConfig) {

        var builder = new StringBuilder("\n");
        builder.append(appConfig.get(GREETING)).append(" ").
                append(appConfig.get(USER_NAME)).append("\n");

        var min = new BigDecimal(appConfig.getProperty(MIN_NUMBER));
        var max = new BigDecimal(appConfig.getProperty(MAX_NUMBER));
        var inc = new BigDecimal(appConfig.getProperty(INCREMENT));

        String type = System.getProperty(TYPE, DEFAULT_TYPE);
        String pattern = getPattern(max);

        builder.append(String.format(pattern, type));

        List<BigDecimal> numbers = new ArrayList<>();
        for (var i = min; i.compareTo(max) <= 0; i = i.add(inc)) {
            numbers.add(i);
            builder.append(String.format(pattern, i));
        }
        builder.append("\n");

        numbers.forEach(row -> {
            builder.append(String.format(pattern, row));
            numbers.forEach(col -> {
                builder.append(String.format(pattern, row.multiply(col)));
            });
            builder.append("\n");
        });

        return builder;
    }

    private static String getPattern(BigDecimal max) {
        var wide = max.multiply(max);
        int length = wide.toString().length() + 2;
        return "%" + length + "s";
    }

}



