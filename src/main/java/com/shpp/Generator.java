package com.shpp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Properties;

public class Generator {


    private static final Logger LOGGER = LoggerFactory.getLogger(Generator.class);

    private String table = "";


    public Generator(Properties properties) {
        generateTable(properties);
    }

    private void generateTable(Properties properties) {
        Validation validation = new Validation();
        if (!validation.isNumeric(properties) || validation.isInfinityCycle(properties)) {
            LOGGER.info("Source values is not valid: {}", properties);
            return;
        }
        String type = System.getProperty("type", "int");
        String user = properties.getProperty("user.name");
        String greeting = properties.getProperty("greeting");
        List<Number> sequenceList = new Sequence(properties, type).getSequenceList();
        List<List<Number>> multiplyLists = new Multiply(sequenceList, type).getMultiplyLists();
        String cellSize = getCellSize(multiplyLists);
        table = generateNumbersTable(sequenceList, multiplyLists, type, user, greeting, cellSize);
    }

    private String generateNumbersTable(List<Number> sequenceList, List<List<Number>> multiplyLists,
                                        String type, String user, String greeting, String cellSize) {
        return addHeader(sequenceList, type, user, greeting, cellSize)
                + addBody(sequenceList, multiplyLists , cellSize);
    }

    private String addHeader(List<Number> sequenceList, String type, String user, String greeting,
                             String cellSize) {
        StringBuilder builder = new StringBuilder("\n");
        builder.append(greeting).append(", ")
                .append(user).append("\n")
                .append(String.format(cellSize, type));
        for (Number number : sequenceList) {
            builder.append(String.format(cellSize, number));
        }
        return builder.toString();
    }

    private String addBody(List<Number> sequenceList, List<List<Number>> multiplyLists,
                           String cellSize) {
        int i = 0;
        StringBuilder builder = new StringBuilder("\n");
        for (List<Number> multiplyList : multiplyLists) {
            builder.append(String.format(cellSize, sequenceList.get(i)));
            for (Number number : multiplyList) {
                builder.append(String.format(cellSize, number));
            }
            i++;
            builder.append("\n");
        }
        return builder.toString();
    }

    private String getCellSize (List<List<Number>> multiplyLists) {
        int size = multiplyLists.getLast().getLast().toString().length() + 2;
        return "%" + size + "s";
    }

    public String getTable() {
        return table;
    }

    @Override
    public String toString() {
        return table;
    }

}
