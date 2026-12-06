package com.shpp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    private Config config;
    private List<BigDecimal> numbers;
    private final StringBuilder builder = new StringBuilder();

    @BeforeEach
    void setUp () {
        config = Reader.getConfig();
        numbers = Generator.getNumbers(config);
        Generator.getTitle(builder, config, numbers);
        Generator.getBody(builder, config, numbers);
    }

    @Test
    @DisplayName("Config is not null")
    void configIsNoEmpty() {
        assertNotNull(config, "The config if null");
    }

    @Test
    @DisplayName("List of numbers is not null")
    void listOfNumbersIsNotNull() {
        assertNotNull(numbers, "List of numbers is null");
    }

    @Test
    @DisplayName("List of numbers is no empty")
    void listOfNumbersIsNoEmpty() {
        assertFalse(numbers.isEmpty(), "List of number is empty");
    }

    @Test
    @DisplayName("Builder contains Cyrillic greeting")
    void builderContainsCyrillicGreeting() {
        boolean isCyrillicGreeting = builder.toString().contains("Привіт");
        assertTrue(isCyrillicGreeting, "Builder not contains Привіт");
    }

    @Test
    @DisplayName("Builder contains actual number type")
    void builderContainsActualNumberType() {
        boolean isActualNumberType = builder.toString().contains(config.type());
        assertTrue(isActualNumberType, "Builder not contains actual number type");
    }

}