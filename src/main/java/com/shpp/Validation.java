package com.shpp;

import java.math.BigDecimal;
import java.util.HashMap;


import static com.shpp.Constants.*;

public class Validation {


    public Validation() {
    }

    public Validation(Config config) {

        isInfinityCycle(config);

        for (BigDecimal num : new BigDecimal[]{config.min(), config.max(), config.inc()}) {
            if (isOverMemoryLimit(num, config.type())) {
                throw new IllegalArgumentException("The value over memory limit for this type, num: "
                        + num + " type: " + config.type());
            }
        }

    }

    private void isInfinityCycle(Config config) {
        if (config.min().signum() == 0) {
            throw new IllegalArgumentException("The increment is zero, it's infinity cycle");
        }

        if (config.min().compareTo(config.max()) <= 0 && config.inc().signum() < 0) {
            throw new IllegalArgumentException("The increment less by zero and min less max, it's infinity cycle");
        }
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
        return (current.compareTo(range[MIN]) < 0) || (current.compareTo(range[MAX]) > 0);
    }

}

