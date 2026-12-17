package com.shpp;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;


public class TableGenerator {

    public StringBuilder getTable(Properties properties) {
        new Validation(properties);
        List<BigDecimal> listNumbers = getListNumbers(properties);
        return new StringBuilder();
//        return new StringBuilder()
//                .append(addHeader(properties, listNumbers))
//                .append(addBody(properties, listNumbers));
    }

    public String addBody(Properties properties, List<BigDecimal> listNumbers) {
        String type = System.getProperty("type");
        StringBuilder builder = new StringBuilder("\n");
        listNumbers.forEach(row -> {
            String number = new Validation(properties).isNumberOverloadMemoryByType(
                    row, type) ? "OVERLOAD" : String.valueOf(row);
            builder.append(String.format("%10s", number));
            listNumbers.forEach(col -> {
                String multiply = new Validation(properties).isNumberOverloadMemoryByType(
                        row.multiply(col), type) ? "%10s" : String.valueOf(row.multiply(col));
                builder.append(String.format("%10s", multiply));
            });
            builder.append("\n");
        });
//        return builder.toString();
        return "builder.toString()";
    }

    public String addHeader(Properties properties, List<BigDecimal> listNumbers) {
        StringBuilder builder = new StringBuilder("\n");
        String greeting = properties.getProperty("greeting");
        String user = properties.getProperty("user.name");
        String type = System.getProperty("type");

        builder.append(greeting).append(" ")
                .append(user).append("\n")
                .append(String.format("%10s", type));
        listNumbers.forEach(num -> builder.append(String.format("%10s", num)));
        return builder.toString();
    }

    public List<BigDecimal> getListNumbers(Properties properties) {
        BigDecimal min = new BigDecimal(properties.getProperty("minimum"));
        BigDecimal max = new BigDecimal(properties.getProperty("maximum"));
        BigDecimal inc = new BigDecimal(properties.getProperty("increment"));
        ArrayList<BigDecimal> listNumbers = new ArrayList<>();
        for (var i = min; i.compareTo(max) <= 0 ; i = i.add(inc)) {
            listNumbers.add(i);
        }
        return listNumbers;
    }

}
