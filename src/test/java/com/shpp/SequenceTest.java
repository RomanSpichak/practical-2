package com.shpp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

class SequenceTest {

    @ParameterizedTest()
    @DisplayName("The sequence list is correct, (type, min, max, inc, size)")
    @CsvSource({
            "double, 2.5, 10, 2.5, 4",
            "byte, -2, 8, 1, 11",
            "float, 1, 2, 0.25, 5",
            "int, 5, 25, 5, 5",
            "big, 1, 3, 0.33, 7",
            "big, 1000, 6000, 500, 11"
    })
    void getSequenceListTest(String type, String min, String max, String inc, Integer expected) {
        Properties properties = new Reader().getProperties();
        properties.setProperty("minimum", min);
        properties.setProperty("maximum", max);
        properties.setProperty("increment", inc);
        List<Number> list = new Sequence(properties, type).getSequenceList();
        assertEquals(expected, list.size(), "The of sequence is not correct");
    }

}
