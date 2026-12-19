package com.shpp;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

public class Sequence {

    private final String MIN = "minimum";
    private final String MAX = "maximum";
    private final String INC = "increment";


    public final List<Number> getSequenceList(Properties properties) {
        String type = properties.getProperty("type", "int");
        List<Number> list = new ArrayList<>();
        switch (type) {
            case "big" -> getBigNumbersList(properties, list);
            case "float", "double" -> getDoubleNumbersList(properties, list);
            default -> getIntegerNuumbersList(properties, list);
        }
        return list;
    }

    private void getIntegerNuumbersList(Properties properties, List<Number> list) {
        long min = Long.parseLong(properties.getProperty(MIN));
        long max = Long.parseLong(properties.getProperty(MAX));
        long inc = Long.parseLong(properties.getProperty(INC));
        for (long i = min; i <= max ; i += inc) {
            list.add(i);
        }
    }

    private void getDoubleNumbersList(Properties properties, List<Number> list) {
        double min = Double.parseDouble(properties.getProperty(MIN));
        double max = Double.parseDouble(properties.getProperty(MAX));
        double inc = Double.parseDouble(properties.getProperty(INC));
        for (double i = min; i <= max ; i += inc) {
            list.add(i);
        }
    }

    private void getBigNumbersList(Properties properties, List<Number> list) {
        BigDecimal min = new BigDecimal(properties.getProperty(MIN));
        BigDecimal max = new BigDecimal(properties.getProperty(MAX));
        BigDecimal inc = new BigDecimal(properties.getProperty(INC));
        for (BigDecimal i = min; i.compareTo(max) <= 0; i = i.add(inc)) {
            list.add(i);
        }
    }

}
