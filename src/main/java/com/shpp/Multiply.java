package com.shpp;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Multiply {


    private final List<List<Number>> multiplyLists = new ArrayList<>();

    public Multiply(List<Number> sequenceList, String type) {
        calcMultiplyLists(sequenceList, type);
    }

    private void calcMultiplyLists(List<Number> sequenceList, String type) {
        switch (type) {
            case "big" -> getBigsMultiplyLists(sequenceList, multiplyLists);
            case "float", "double" -> getDoublesMultiplyLists(sequenceList, multiplyLists);
            default -> getIntegersMultiplyLists(sequenceList, multiplyLists);
        }
    }

    private void getIntegersMultiplyLists(List<Number> sequenceList, List<List<Number>> multiplyLists) {
        for (Number row : sequenceList) {
            List<Number> list = new ArrayList<>();
            for (Number col : sequenceList) {
                long curr = row.longValue() * col.longValue();
                list.add(curr);
            }
            multiplyLists.add(list);
        }
    }

    private void getDoublesMultiplyLists(List<Number> sequenceList, List<List<Number>> multiplyLists) {
        for (Number row : sequenceList) {
            List<Number> list = new ArrayList<>();
            for (Number col : sequenceList) {
                double curr = row.doubleValue() * col.doubleValue();
                list.add(curr);
            }
            multiplyLists.add(list);
        }
    }

    private void getBigsMultiplyLists(List<Number> sequenceList, List<List<Number>> multiplyLists) {
        for (Number row : sequenceList) {
            List<Number> list = new ArrayList<>();
            for (Number col : sequenceList) {
                BigDecimal curr = new BigDecimal(String.valueOf(row))
                        .multiply(new BigDecimal(String.valueOf(col)));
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
