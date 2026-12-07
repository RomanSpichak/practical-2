package com.shpp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.HashMap;

import static com.shpp.Constants.*;

public class Validation {


    private static final Logger LOG = LoggerFactory.getLogger(Validation.class);

    public Validation() {
    }

    public Validation(Config config) {

        if (isNumbersDoInfinityCycle(config.min(), config.max(), config.inc())) {
            LOG.error("Change properties, cause they do infinite cycle");
        }

        for (BigDecimal num : new BigDecimal[]{config.min(), config.max(), config.inc()}) {
            if (isOverMemoryLimit(num, config.type())) {
                throw new IllegalArgumentException("The value over memory limit for this type, nums: "
                        + num + " type: " + config.type());
            }
        }


    }

    public boolean isNumbersDoInfinityCycle(BigDecimal min, BigDecimal max, BigDecimal inc) {
        if (inc.signum() == 0) {
            throw new IllegalArgumentException("The increment is zero, it's infinity cycle");
        }

        if (min.compareTo(max) < 0 && inc.signum() < 0) {
            throw new IllegalArgumentException("The increment less by zero and min less max, it's infinity cycle");
        }
        return false;
    }

    public boolean isOverMemoryLimit(BigDecimal current, String type) {
        HashMap<String, BigDecimal[]> map = new HashMap<>();
        map.put(BYTE, new BigDecimal[]{BigDecimal.valueOf(Byte.MIN_VALUE), BigDecimal.valueOf(Byte.MAX_VALUE)});
        map.put(SHORT, new BigDecimal[]{BigDecimal.valueOf(Short.MIN_VALUE), BigDecimal.valueOf(Short.MAX_VALUE)});
        map.put(INT, new BigDecimal[]{BigDecimal.valueOf(Integer.MIN_VALUE), BigDecimal.valueOf(Integer.MAX_VALUE)});
        map.put(LONG, new BigDecimal[]{BigDecimal.valueOf(Long.MIN_VALUE), BigDecimal.valueOf(Long.MAX_VALUE)});
        map.put(FLOAT, new BigDecimal[]{BigDecimal.valueOf(-Float.MAX_VALUE), BigDecimal.valueOf(Float.MAX_VALUE)});
        map.put(DOUBLE, new BigDecimal[]{BigDecimal.valueOf(-Double.MAX_VALUE), BigDecimal.valueOf(Double.MAX_VALUE)});
        var range = map.get(type);
        if (range == null) {
            throw new IllegalArgumentException("Unknow type, please check and try again: " + type);
        }
        return (current.compareTo(range[MIN_VAL]) < 0) || (current.compareTo(range[MAX_VAL]) > 0);
    }

}

