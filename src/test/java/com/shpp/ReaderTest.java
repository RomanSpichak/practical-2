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
        assertTrue(properties.isEmpty(), "Properties file is not found, check and tyr again");
    }

}
