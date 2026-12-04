package com.shpp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.HashMap;

import static com.shpp.Constants.*;

public final class Validation {


    private static final Logger log = LoggerFactory.getLogger(Validation.class);

    private Validation() {
    }

    public static boolean isNoValidVariables(BigDecimal min, BigDecimal max, BigDecimal inc) {
        if (min.compareTo(max) == 0) {
            log.error("The maximum and minimum numbers same values");
            throw new IllegalArgumentException("The minimum and maximum numbers same values");
        }
        if (inc.compareTo(max) == 0) {
            log.error("The increment and maximum numbers same values");
            throw new IllegalArgumentException("The minimum and maximum numbers same values");
        }
        if (min.signum() > 0 && max.signum() > 0 && inc.signum() < 0) {
            log.error("The minimum and maximum are positive and the increment is negative");
            throw new IllegalArgumentException("The minimum and maximum are positive and the increment is negative");
        }
        if (min.signum() < 0 && max.signum() < 0 && inc.signum() > 0) {
            log.error("The minimum and maximum are negative and the increment is positive");
            throw new IllegalArgumentException("The minimum and maximum are negative and the increment is positive");
        }
        return inc.signum() == 0;
    }

    public static boolean isOverloaded(BigDecimal current, String type) {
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
            throw new IllegalArgumentException("Unknow this type: " + type);
        }
        return (current.compareTo(range[MIN]) < 0) || (current.compareTo(range[MAX]) > 0);
    }

}
