package com.shpp;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Multiply {


    private static final Logger LOGGER = LoggerFactory.getLogger(Multiply.class);

    private static final Validation validation = new Validation();

    private final List<List<Number>> multiplyLists = new ArrayList<>();


    public Multiply(List<Number> sequenceList, String type) {
        calcMultiplyLists(sequenceList, type);
    }

    private void calcMultiplyLists(List<Number> sequenceList, String type) {
        switch (type) {
            case "big" -> getBigsMultiplyLists(sequenceList, multiplyLists, type);
            case "float", "double" -> getDoublesMultiplyLists(sequenceList, multiplyLists, type);
            default -> getIntegersMultiplyLists(sequenceList, multiplyLists, type);
        }
    }

    private void getIntegersMultiplyLists(List<Number> sequenceList, List<List<Number>> multiplyLists,
                                          String type) {
        for (Number row : sequenceList) {
            List<Number> list = new ArrayList<>();
            for (Number col : sequenceList) {
                long curr = row.longValue() * col.longValue();
                if (validation.isOverRange(curr, type)) {
                    LOGGER.info("The current integer value: {} is over range by type: {}", curr, type);
                    return;
                }
                list.add(curr);
            }
            multiplyLists.add(list);
        }
    }

    private void getDoublesMultiplyLists(List<Number> sequenceList, List<List<Number>> multiplyLists,
                                         String type) {
        for (Number row : sequenceList) {
            List<Number> list = new ArrayList<>();
            for (Number col : sequenceList) {
                double curr = row.doubleValue() * col.doubleValue();
                if (validation.isOverRange(curr, type)) {
                    LOGGER.info("The current double value: {} is over range by type: {}", curr, type);
                    return;
                }
                list.add(curr);
            }
            multiplyLists.add(list);
        }
    }

    private void getBigsMultiplyLists(List<Number> sequenceList, List<List<Number>> multiplyLists,
                                      String type) {
        for (Number row : sequenceList) {
            List<Number> list = new ArrayList<>();
            for (Number col : sequenceList) {
                BigDecimal curr = new BigDecimal(String.valueOf(row))
                        .multiply(new BigDecimal(String.valueOf(col)));
                if (validation.isOverRange(curr, type)) {
                    LOGGER.info("The current big value: {} is over range by type: {}", curr, type);
                    return;
                }
                list.add(curr);
            }
            multiplyLists.add(list);
        }
    }

    public List<List<Number>> getMultiplyLists() {
        return multiplyLists;
    }

    @Override
    public String toString() {
        return  multiplyLists.toString();
    }

}
