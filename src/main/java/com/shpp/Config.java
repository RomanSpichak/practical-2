package com.shpp;

import java.math.BigDecimal;

public record Config(
        String greeting,
        String user,
        BigDecimal min,
        BigDecimal max,
        BigDecimal inc,
        String type
) {}
