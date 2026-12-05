package com.shpp;

import java.math.BigDecimal;
import java.util.List;
import java.util.Properties;
import java.util.stream.Stream;

import static com.shpp.Constants.*;

public class Table {

    private Table() {
    }

    public static String getTableNums (Properties appConfig) {

        var min = new BigDecimal(appConfig.getProperty(MIN_NUMBER));
        var max = new BigDecimal(appConfig.getProperty(MAX_NUMBER));
        var inc = new BigDecimal(appConfig.getProperty(INCREMENT));

        var type = System.getProperty(TYPE, DEFAULT_TYPE).toLowerCase();
        var result = new StringBuilder("\n");
        Builder.addGreeting(appConfig, result);
        var pattern = Builder.getPattern(max);

        List<BigDecimal> numbers = Stream
                .iterate(min,
                        i -> i.compareTo(max) <= 0,
                        i -> i.add(inc))
                .toList();

        numbers.forEach(row -> {
            numbers.forEach(col -> {
                var curr = row.multiply(col);
                result.append(Validation.isOverloaded(curr, type) ?
                        String.format(pattern, OVER_LIMIT) :
                        String.format(pattern, curr));
            });
            result.append("\n");
        });
        return result.toString();
    }

}