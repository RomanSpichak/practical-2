package com.shpp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

class SequenceTest {

    @Test
    @DisplayName("Sequence list should be not empty")
    void getSequenceList() {
        Properties properties = Reader.getProperties();
        List<Number> list = new Sequence().getSequenceList(properties);
        assertFalse(list.isEmpty(), "Sequence list is empty");
        System.out.println("list = " + list);
    }

}