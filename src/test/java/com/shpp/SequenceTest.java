package com.shpp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

class SequenceTest {

    @Test
    @DisplayName("The sequence list is correct")
    void getSequenceList() {
        Properties properties = new Reader().getProperties();
        properties.setProperty("type", "double");
        properties.setProperty("minimum", "2.5");
        properties.setProperty("maximum", "10");
        properties.setProperty("increment", "2.5");
        List<Number> list = new Sequence(properties).getSequenceList();
        boolean isEmpty = list.isEmpty();
        boolean isSizeEqualsFour = list.size() == 4;
        boolean isCorrectSequenceList = !isEmpty && isSizeEqualsFour;
        assertTrue(isCorrectSequenceList, "The list with sequence is not correct");
    }

}
