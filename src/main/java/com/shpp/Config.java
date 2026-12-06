package com.shpp;

import java.math.BigDecimal;

public record Config(
        String greeting,
        String userName,
        BigDecimal min,
        BigDecimal max,
        BigDecimal inc,
        String type,
        String wide
) {}
