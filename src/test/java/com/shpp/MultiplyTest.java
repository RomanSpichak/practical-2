package com.shpp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

class MultiplyTest {

    @Test
    @DisplayName("The multiply lists is correct")
    void getMultiplyLists() {
        Properties properties = new Reader().getProperties();
        String type = "int";
        properties.setProperty("minimum", "2");
        properties.setProperty("maximum", "10");
        properties.setProperty("increment", "2");
        List<Number> sequenceList = new Sequence(properties, type).getSequenceList();
        List<List<Number>> multiplyLists = new Multiply(sequenceList, type).getMultiplyLists();
        int[] expected = {4, 8, 12, 16, 20};
        int[] actual = new int[expected.length];
        for (int i = 0; i < actual.length; i++) {
            actual[i] = multiplyLists.getFirst().get(i).intValue();
        }
        assertArrayEquals(expected, actual, "The multiply lists is not correct");
    }

}
