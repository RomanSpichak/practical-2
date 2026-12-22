package com.shpp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

class GeneratorTest {

    @Test
    @DisplayName("The table is not empty")
    void getTable() {
        Properties properties = new Reader().getProperties();
        String table = new Generator(properties).getTable();
        assertFalse(table.isEmpty(), "The table is empty");
    }

}