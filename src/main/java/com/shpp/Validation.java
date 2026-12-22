package com.shpp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Properties;


public class Validation {

    private static final String BYTE = "byte";
    private static final String SHORT = "short";
    private static final String INT = "int";
    private static final String LONG = "long";
    private static final String FLOAT = "float";
    private static final String DOUBLE = "double";
    private static final String MINIMUM = "minimum";
    private static final String MAXIMUM = "maximum";
    private static final String INCREMENT = "increment";

    private static final Logger LOGGER = LoggerFactory.getLogger(Validation.class);

    private static final Map<String, List<Number>> rangeMap = Map.of(
            BYTE, List.of(Byte.MIN_VALUE, Byte.MAX_VALUE),
            SHORT, List.of(Short.MIN_VALUE, Short.MAX_VALUE),
            INT, List.of(Integer.MIN_VALUE, Integer.MAX_VALUE),
            LONG, List.of(Long.MIN_VALUE, Long.MAX_VALUE),
            FLOAT, List.of(-Float.MAX_VALUE, Float.MAX_VALUE),
            DOUBLE, List.of(-Double.MAX_VALUE, Double.MAX_VALUE)
    );


    public boolean isNumeric(Properties properties) {
        try {
            Double.parseDouble(properties.getProperty(MINIMUM));
            Double.parseDouble(properties.getProperty(MAXIMUM));
            Double.parseDouble(properties.getProperty(INCREMENT));
        } catch (NumberFormatException e) {
            throw new NumberFormatException("The source numbers is not numeric" + e);
        }
        return true;
    }

    public boolean isInfinityCycle(Properties properties) {
        BigDecimal min = new BigDecimal(properties.getProperty(MINIMUM));
        BigDecimal max = new BigDecimal(properties.getProperty(MAXIMUM));
        BigDecimal inc = new BigDecimal(properties.getProperty(INCREMENT));
        if (inc.signum() == 0) {
            LOGGER.info("The increment: {} is zero, it's infinity cycle", inc);
            return true;
        }
        if (min.compareTo(max) < 0 && inc.signum() < 0) {
            LOGGER.info("The increment: {} less by zero, and min: {} less by max: {}", inc, min, max);
            return true;
        }
        return false;
    }

    public boolean isOverRange(Number number, String type) {
        List<Number> range = rangeMap.get(type);
        switch (type) {
            case BYTE -> {
                return number.byteValue() < range.getFirst().byteValue()
                        || number.byteValue() > range.getLast().byteValue();
            }
            case SHORT -> {
                return number.shortValue() < range.getFirst().shortValue()
                        || number.shortValue() > range.getLast().shortValue();
            }
            case INT -> {
                return number.intValue() < range.getFirst().intValue()
                        || number.intValue() > range.getLast().intValue();
            }
            case LONG -> {
                return number.longValue() < range.getFirst().longValue()
                        || number.longValue() > range.getLast().longValue();
            }
            case FLOAT -> {
                return number.floatValue() < range.getFirst().floatValue()
                        || number.floatValue() > range.getLast().floatValue();
            }
            default -> {
                return number.doubleValue() < range.getFirst().doubleValue()
                        || number.doubleValue() > range.getLast().doubleValue();
            }
        }
    }

}
