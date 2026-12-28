package com.shpp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class Sequence {

    private static final String MINIMUM = "minimum";
    private static final String MAXIMUM = "maximum";
    private static final String INCREMENT = "increment";

    private static final Logger LOGGER = LoggerFactory.getLogger(Sequence.class);

    private final Validation validation = new Validation();

    private final List<Number> sequenceList = new ArrayList<>();


    public Sequence(Properties properties, String type) {
        calcNumbersToList(properties, type);
    }

    private void calcNumbersToList(Properties properties, String type) {
        switch (type) {
            case "big" -> getBigsList(properties, sequenceList);
            case "float", "double" -> getDoublesList(properties, sequenceList, type);
            default -> getIntegersList(properties, sequenceList, type);
        }
    }

    private void getIntegersList(Properties properties, List<Number> list, String type) {
        long min = Long.parseLong(properties.getProperty(MINIMUM));
        long max = Long.parseLong(properties.getProperty(MAXIMUM));
        long inc = Long.parseLong(properties.getProperty(INCREMENT));
        for (long i = min; i <= max ; i += inc) {
            if (validation.isOverRange(i, type)) {
                LOGGER.error("The current integer value: {} is over range by type: {}", i, type);
                return;
            }
            list.add(i);
        }
    }

    private void getDoublesList(Properties properties, List<Number> list, String type) {
        double min = Double.parseDouble(properties.getProperty(MINIMUM));
        double max = Double.parseDouble(properties.getProperty(MAXIMUM));
        double inc = Double.parseDouble(properties.getProperty(INCREMENT));
        for (double i = min; i <= max ; i += inc) {
            if (validation.isOverRange(i, type)) {
                LOGGER.error("The current double value: {} is over range by type: {}", i, type);
                return;
            }
            list.add(i);
        }
    }

    private void getBigsList(Properties properties, List<Number> list) {
        BigDecimal min = new BigDecimal(properties.getProperty(MINIMUM));
        BigDecimal max = new BigDecimal(properties.getProperty(MAXIMUM));
        BigDecimal inc = new BigDecimal(properties.getProperty(INCREMENT));
        for (BigDecimal i = min; i.compareTo(max) <= 0; i = i.add(inc)) {
            list.add(i);
        }
    }

    public List<Number> getSequenceList() {
        return sequenceList;
    }

    @Override
    public String toString() {
        return sequenceList.toString();
    }

}
