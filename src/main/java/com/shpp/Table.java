package com.shpp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.*;

import static com.shpp.Constants.*;


public final class Table {

    private static final Logger log = LoggerFactory.getLogger(Table.class);

    private Table() {
    }

    public static StringBuilder getTable(Properties appConfig) {

        var builder = new StringBuilder("\n");

        Builder.addGreeting(appConfig, builder);

        var min = new BigDecimal(appConfig.getProperty(MIN_NUMBER));
        var max = new BigDecimal(appConfig.getProperty(MAX_NUMBER));
        var inc = new BigDecimal(appConfig.getProperty(INCREMENT));

        if(Validation.isNoValidVariables(min, max, inc)) {
            log.error("The values do endless cycle, please chick the values");
            throw new IllegalArgumentException("The values do endless cycle, please chick the values");
        }

        String type = System.getProperty(TYPE, DEFAULT_TYPE).toLowerCase();
        String pattern = Builder.getPattern(max);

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
                var current = row.multiply(col);
                if (Validation.isOverloaded(current, type)) {
                    builder.append(String.format(pattern, OVER_LIMIT));
                } else {
                    builder.append(String.format(pattern, current));
                }
            });
            builder.append("\n");
        });
        return builder;
    }

}
