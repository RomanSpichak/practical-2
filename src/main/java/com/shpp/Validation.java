package com.shpp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Properties;


public class Validation {

    private static final Logger LOGGER = LoggerFactory.getLogger(Validation.class);

    public static final Map<String, List<BigDecimal>> hashMap = Map.of(
            "byte", List.of(BigDecimal.valueOf(Byte.MIN_VALUE), BigDecimal.valueOf(Byte.MAX_VALUE)),
            "short", List.of(BigDecimal.valueOf(Short.MIN_VALUE), BigDecimal.valueOf(Short.MAX_VALUE)),
            "int", List.of(BigDecimal.valueOf(Integer.MIN_VALUE), BigDecimal.valueOf(Integer.MAX_VALUE)),
            "long", List.of(BigDecimal.valueOf(Long.MIN_VALUE), BigDecimal.valueOf(Long.MAX_VALUE)),
            "float", List.of(BigDecimal.valueOf(-Float.MAX_VALUE), BigDecimal.valueOf(Float.MAX_VALUE)),
            "double", List.of(BigDecimal.valueOf(-Double.MAX_VALUE), BigDecimal.valueOf(Double.MAX_VALUE))
    );



    public Validation(Properties properties) {
        BigDecimal min = new BigDecimal(properties.getProperty("minimum"));
        BigDecimal max = new BigDecimal(properties.getProperty("maximum"));
        BigDecimal inc = new BigDecimal(properties.getProperty("increment"));

        if (isNumbersDoInfinityCycle(min, max, inc)) {
            throw new IllegalArgumentException("Change properties values, they do infinity cycle"
                    + " min: " + min + " max: " + max + " inc: " + inc);
        }
    }

    public boolean isNumbersDoInfinityCycle(BigDecimal min, BigDecimal max, BigDecimal inc) {
        if (inc.signum() == 0) {
            LOGGER.error("The increment is zero, it's infinity cycle");
            return true;
        }
        if (min.compareTo(max) < 0 && inc.signum() < 0) {
            LOGGER.error("The increment less by zero and min less by max, it's infinity cycle");
            return true;
        }
        return false;
    }

    public boolean isNumberOverloadMemoryByType(BigDecimal current, String type) {
        List<BigDecimal> range = hashMap.get(type);
        if (range == null) {
            throw new IllegalArgumentException("Unknown type, please change and try again: " + type);
        }
        return (current.compareTo(range.getFirst()) < 0) || (current.compareTo(range.getLast()) > 0);
    }

}
