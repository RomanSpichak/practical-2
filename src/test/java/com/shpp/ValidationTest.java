package com.shpp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;


class ValidationTest {

    private Config config;

    @ParameterizedTest
    @DisplayName("Return false if number not overload memory by type")
    @CsvSource({
            "-128, byte, false",
            "127, byte, false",
            "-32768, short, false",
            "32767, short, false",
            "-32768, int, false",
            "32767, int, false",
//            "0x8000000000000000L, long, false",
//            "0x7fffffffffffffffL, long, false",
//            "-3.4028235E38f, float, false",
//            "3.4028235E38f, float, false",
            "-1.7976931348623157E308, double, false",
            "1.7976931348623157E308, double, false",
    })
    void overLoadMemoryNumberByTypeTest(BigDecimal number, String type, boolean expected) {
        assertEquals(expected, new Validation().isOverMemoryLimit(number, type));
    }

    @Test
    @DisplayName("Return false if increment numbers not do infinity cycle")
    void returnFalseIfIncrementNumbersNotDoInfinityTest() {
        assertEquals(false, new Validation().isNumbersDoInfinityCycle(
                new BigDecimal(2), new BigDecimal(22), new BigDecimal(2)));
    }

//    @Test
//    @DisplayName("Return throw illegal argument exception")
//    void returnThrowIllegalArgumentException() {
//        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
//                () -> new Validation().isNumbersDoInfinityCycle(
//                        new BigDecimal(0), new BigDecimal(0), new BigDecimal(0)));
//    }

}