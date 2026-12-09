package com.shpp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;


class ValidationTest {


    @ParameterizedTest
    @DisplayName("Return true if numbers do infinity cycle")
    @CsvSource({
            "2, 22, 0",
            "-2, 2, -1",
    })
    void returnTrueIfNumbersDoInfinityCycleTest(BigDecimal min, BigDecimal max, BigDecimal inc) {
        assertTrue(new Validation(Reader.getConfig()).isNumbersDoInfinityCycle(min, max, inc));
    }


    @ParameterizedTest
    @DisplayName("Return false if number not overload memory by type")
    @CsvSource({
            "-128, byte",
            "127, byte",
            "-32768, short",
            "32767, short",
            "-32768, int",
            "32767, int",
            "-9223372036854775808, long",
            "9223372036854775807, long",
            "-3.4028234663852886E38, float",
            "3.4028234663852886E38, float",
            "-1.7976931348623157E308, double",
            "1.7976931348623157E308, double",
    })
    void isNumberOverloadMemoryByTypeTest(BigDecimal number, String type) {
        assertFalse(new Validation(Reader.getConfig()).isNumberOverloadMemoryByType(number, type));
    }


}