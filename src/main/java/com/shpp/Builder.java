package com.shpp;

import java.math.BigDecimal;
import java.util.Properties;

import static com.shpp.Constants.*;

public class Builder {

    private Builder() {
    }

    public static void addGreeting(Properties appConfig, StringBuilder builder) {
        builder.append(appConfig.get(GREETING)).
                append(" ").
                append(appConfig.get(USER_NAME)).
                append("\n");
    }

    public static String getPattern(BigDecimal max) {
        var wide = max.multiply(max);
        int length = wide.toString().length() + PADDING;
        return "%" + length + "s";
    }

}
