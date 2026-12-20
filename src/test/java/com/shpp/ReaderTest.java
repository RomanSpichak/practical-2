package com.shpp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

class ReaderTest {

    @Test
    @DisplayName("Return true if properties is correct")
    void getProperties() {
        Properties properties = new Reader().getProperties();
        String greeting = properties.getProperty("greeting");
        boolean isEmpty = properties.isEmpty();
        boolean isExternalAndCyrillic = greeting.contains("зовнішнього");
        boolean isCorrect = !isEmpty && isExternalAndCyrillic;
        assertTrue(isCorrect, "Properties file is not correct, check and tyr again");
    }

}
