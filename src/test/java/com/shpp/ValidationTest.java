package com.shpp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

class ValidationTest {

    private Properties properties;
    private Validation validation;

    @BeforeEach
    void setUp() {
        properties = new Reader().getProperties();
        validation = new Validation();
    }

    @ParameterizedTest
    @DisplayName("Return NumberFormatException if source values is not numeric (min, max, inc)")
    @CsvSource({
            "a, 10, 5",
            "5, b, 5",
            "5, 10, c",
            "a, b, c"
    })
    void isNumeric(String min, String max, String inc) {
        properties.setProperty("minimum", min);
        properties.setProperty("maximum", max);
        properties.setProperty("increment", inc);
        assertThrows(NumberFormatException.class, () -> validation.isNumeric(properties),
                "The source values is not numeric");
    }

    @ParameterizedTest
    @DisplayName("The source values not do infinity cycle (min, max, inc)")
    @CsvSource({
            "2, 10, 0",
            "2, 10, -2"
    })
    void isInfinityCycle(String min, String max, String inc) {
        properties.setProperty("minimum", min);
        properties.setProperty("maximum", max);
        properties.setProperty("increment", inc);
        assertTrue(validation.isInfinityCycle(properties), "The source values do infinity cycle");
    }

    private static List<Arguments> testCases() {
        return List.of(
                Arguments.of(Byte.MIN_VALUE, "byte", false),
                Arguments.of(Byte.MAX_VALUE, "byte", false),
                Arguments.of(Short.MIN_VALUE, "short", false),
                Arguments.of(Short.MAX_VALUE, "short", false),
                Arguments.of(Integer.MIN_VALUE, "int", false),
                Arguments.of(Integer.MAX_VALUE, "int", false),
                Arguments.of(Long.MIN_VALUE, "long", false),
                Arguments.of(Long.MAX_VALUE, "long", false),
                Arguments.of(-Float.MAX_VALUE, "float", false),
                Arguments.of(Float.MAX_VALUE, "float", false),
                Arguments.of(-Double.MAX_VALUE, "double", false),
                Arguments.of(Double.MAX_VALUE, "double", false)
        );
    }
    @ParameterizedTest
    @DisplayName("Is over range number by type (number, type, result)")
    @MethodSource("testCases")
    void isOverRange(Number number, String type, boolean expected) {
        assertEquals(expected, validation.isOverRange(number, type));
    }

}
