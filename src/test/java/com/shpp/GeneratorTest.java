package com.shpp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertThrows;

class GeneratorTest {


    @Test
    @DisplayName("Should throws Exception if is not Numeric type")
    void shouldTrowsExceptionIfIsNotNumeric() {
        var min = BigDecimal.ZERO;
        var max = BigDecimal.ZERO;
        var inc = BigDecimal.ONE;
        assertThrows(IllegalArgumentException.class, () -> Validation.isNoValidVariables(
                min, max, inc));
    }


}