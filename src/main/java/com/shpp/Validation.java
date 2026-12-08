package com.shpp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.HashMap;

import static com.shpp.Constants.*;

public class Validation {


    private static final Logger LOG = LoggerFactory.getLogger(Validation.class);

    public Validation() {
        var config = Reader.getConfig();
        for (BigDecimal num : new BigDecimal[]{config.min(), config.max(), config.inc()}) {
            if (isNumbersDoInfinityCycle(config.min(), config.max(), config.inc())) {
                throw new IllegalArgumentException("Change properties values, they do infinite cycle"
                        + " min: " + config.min() + " max: " + config.max() + " inc: " + config.inc());
            }
            if (isNumberOverloadMemoryByType(num, config.type())) {
                throw new IllegalArgumentException("The value number overload memory limit for this type"
                        + " num: " + num + " type: " + config.type());
            }
        }

    }

    public boolean isNumbersDoInfinityCycle(BigDecimal min, BigDecimal max, BigDecimal inc) {
        if (inc.signum() == 0) {
            LOG.error("The increment is zero, it's infinity cycle");
            return true;
        }
        if (min.compareTo(max) < 0 && inc.signum() < 0) {
            LOG.error("The increment less by zero and min less by max, it's infinity cycle");
            return true;
        }
        return false;
    }

    public boolean isNumberOverloadMemoryByType(BigDecimal current, String type) {
        var hashMap = new HashMap<String, BigDecimal[]>();
        hashMap.put(BYTE,
                new BigDecimal[]{BigDecimal.valueOf(Byte.MIN_VALUE), BigDecimal.valueOf(Byte.MAX_VALUE)});
        hashMap.put(SHORT,
                new BigDecimal[]{BigDecimal.valueOf(Short.MIN_VALUE), BigDecimal.valueOf(Short.MAX_VALUE)});
        hashMap.put(INT,
                new BigDecimal[]{BigDecimal.valueOf(Integer.MIN_VALUE), BigDecimal.valueOf(Integer.MAX_VALUE)});
        hashMap.put(LONG,
                new BigDecimal[]{BigDecimal.valueOf(Long.MIN_VALUE), BigDecimal.valueOf(Long.MAX_VALUE)});
        hashMap.put(FLOAT,
                new BigDecimal[]{BigDecimal.valueOf(-Float.MAX_VALUE), BigDecimal.valueOf(Float.MAX_VALUE)});
        hashMap.put(DOUBLE,
                new BigDecimal[]{BigDecimal.valueOf(-Double.MAX_VALUE), BigDecimal.valueOf(Double.MAX_VALUE)});
        var range = hashMap.get(type.toLowerCase());
        if (range == null) {
            throw new IllegalArgumentException("Unknow type, please check and try again: " + type);
        }
        return (current.compareTo(range[MIN_VAL]) < 0) || (current.compareTo(range[MAX_VAL]) > 0);
    }

}

