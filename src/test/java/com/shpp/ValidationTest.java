package com.shpp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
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
        Config config = Reader.getConfig(Reader.getProperties());
        assertTrue(new Validation(config).isNumbersDoInfinityCycle(min, max, inc),
                "The values of numbers do infinity cycle");
    }

    @ParameterizedTest
    @DisplayName("Return false if number not overload memory by type")
    @CsvSource({
            "-128, byte", "127, byte",
            "-32768, short", "32767, short",
            "-2147483648, int", "2147483647, int",
            "-9223372036854775808, long", "9223372036854775807, long",
            "-3.4028234663852886E38, float", "3.4028234663852886E38, float",
            "-1.7976931348623157E308, double", "1.7976931348623157E308, double",
    })
    void isNumberOverloadMemoryByTypeTest(BigDecimal number, String type) {
        Config config = Reader.getConfig(Reader.getProperties());
        assertFalse(new Validation(config).isNumberOverloadMemoryByType(number, type),
                "The values of numbers overload memory from this type");
    }

    @Test
    @DisplayName("Return false if Long and Float not overload memory by MAX and MIN values")
    void returnTrueIfLongNotOverloadMemoryMaxAndMinValuesTest() {
        Config config = Reader.getConfig(Reader.getProperties());
        assertFalse(new Validation(config).
                isNumberOverloadMemoryByType(new BigDecimal(Long.MIN_VALUE), "long"));
        assertFalse(new Validation(config).
                isNumberOverloadMemoryByType(new BigDecimal(Long.MAX_VALUE), "long"));
        assertFalse(new Validation(config).
                isNumberOverloadMemoryByType(new BigDecimal(-Float.MAX_VALUE), "float"));
        assertFalse(new Validation(config).
                isNumberOverloadMemoryByType(new BigDecimal(Float.MAX_VALUE), "float"));
    }

}
