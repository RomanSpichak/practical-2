package com.shpp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;

class TableGeneratorTest {

    private Config config;
    private TableGenerator generator;
    private List<BigDecimal> list;

    @BeforeEach
    void setUp() {
        config = Reader.getConfig(Reader.getProperties());
        generator = new TableGenerator();
        list = List.of(BigDecimal.valueOf(2), BigDecimal.valueOf(4),
                BigDecimal.valueOf(6), BigDecimal.valueOf(8), BigDecimal.valueOf(10));
    }

    @Test
    @DisplayName("Return true if table is no empty")
    void getTableTest() {
        assertFalse(generator.getTable(config).isEmpty(), "The table is empty");
    }

    @Test
    @DisplayName("Return true if body is no empty")
    void addBodyTest() {
        assertFalse(generator.addBody(config, list).isEmpty(), "The body is empty");
    }

    @Test
    @DisplayName("Return true if header is no empty")
    void addHeaderTest() {
        assertFalse(generator.addHeader(config, list).isEmpty(), "The header is empty");
    }

    @Test
    @DisplayName("Return true if list is no empty")
    void getListNumbersTest() {
        assertFalse(generator.getListNumbers(config).isEmpty(), "The list of numbers is empty");
    }

}
