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
        builder.append(appConfig.get(GREETING)).append(" ").
                append(appConfig.get(USER_NAME)).append("\n");

        var min = new BigDecimal(appConfig.getProperty(MIN_NUMBER));
        var max = new BigDecimal(appConfig.getProperty(MAX_NUMBER));
        var inc = new BigDecimal(appConfig.getProperty(INCREMENT));

        if(isNoValidVariables(min, max, inc)) {
            log.error("The values do endless cycle, please chick the values");
        }

        String type = System.getProperty(TYPE, DEFAULT_TYPE).toLowerCase();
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
                var current = row.multiply(col);
                if (isOverloaded(current, type)) {
                    builder.append(String.format(pattern, OVER_LIMIT));
                } else {
                    builder.append(String.format(pattern, current));
                }
            });
            builder.append("\n");
        });

        return builder;
    }

    private static boolean isNoValidVariables(BigDecimal min, BigDecimal max, BigDecimal inc) {
        if (min.compareTo(max) == 0 || inc.compareTo(max) == 0) {
            log.error("The max and min equals, or inc and max equals");
            return true;
        }
        if (min.signum() > 0 && max.signum() > 0 && inc.signum() < 0) {
            log.error("The min and max positive and the inc negative ");
            return true;
        }
        return inc.signum() == 0;
    }

    private static boolean isOverloaded(BigDecimal current, String type) {
        HashMap<String, BigDecimal[]> map = new HashMap<>();
        map.put(BYTE, new BigDecimal[]{BigDecimal.valueOf(Byte.MIN_VALUE), BigDecimal.valueOf(Byte.MAX_VALUE)});
        map.put(SHORT, new BigDecimal[]{BigDecimal.valueOf(Short.MIN_VALUE), BigDecimal.valueOf(Short.MAX_VALUE)});
        map.put(INT, new BigDecimal[]{BigDecimal.valueOf(Integer.MIN_VALUE), BigDecimal.valueOf(Integer.MAX_VALUE)});
        map.put(LONG, new BigDecimal[]{BigDecimal.valueOf(Long.MIN_VALUE), BigDecimal.valueOf(Long.MAX_VALUE)});
        map.put(FLOAT, new BigDecimal[]{BigDecimal.valueOf(-Float.MAX_VALUE), BigDecimal.valueOf(Float.MAX_VALUE)});
        map.put(DOUBLE, new BigDecimal[]{BigDecimal.valueOf(-Double.MAX_VALUE), BigDecimal.valueOf(Double.MAX_VALUE)});
        var range = map.get(type);
        if (range == null) {
            log.error("Unknow type, {}", type);
            return false;
        }
        return (current.compareTo(range[MIN]) < 0) || (current.compareTo(range[MAX]) > 0);
    }

    private static String getPattern(BigDecimal max) {
        var wide = max.multiply(max);
        int length = wide.toString().length() + PADDING;
        return "%" + length + "s";
    }

}



