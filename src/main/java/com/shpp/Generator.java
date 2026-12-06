package com.shpp;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Stream;

import static com.shpp.Constants.*;

public class Generator {

    private Generator() {}

    public static List<BigDecimal> getNumbers(Config config) {
        if (Validation.isNoValidVariables(config.min(), config.max(), config.inc())) {
            throw new IllegalArgumentException("Illegal argument exception");
        }
        return Stream
                .iterate(config.min(),
                        i -> i.compareTo(config.max()) <= 0,
                        i -> i.add(config.inc()))
                .toList();
    }

    private static String format(Serializable object) {
        return String.format(Reader.getConfig().wide(), object);
    }

    public static void getTitle(StringBuilder result, Config config, List<BigDecimal> numbers) {
        result.append("\n")
                .append(config.greeting())
                .append(" ").append(config.userName())
                .append("\n")
                .append(format(config.type()));
        numbers.forEach(i -> {
            var currentNumber = Validation.isOverloaded(i, config.type()) ? OVER_LIMIT : i;
            result.append(format(currentNumber));
        });
        result.append("\n");
    }

    public static void getBody(StringBuilder result, Config config, List<BigDecimal> numbers) {
        numbers.forEach(row -> {
            var currentNumber = Validation.isOverloaded(row, config.type())
                    ? OVER_LIMIT : row;
            result.append(format(currentNumber));

            numbers.forEach(col -> {
                var multiplyNumbers = Validation.isOverloaded(row.multiply(col), config.type())
                        ? OVER_LIMIT : row.multiply(col);
                result.append(format(multiplyNumbers));
            });
            result.append("\n");
        });
    }

}
