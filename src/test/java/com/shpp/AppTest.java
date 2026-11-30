package com.shpp;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Properties;

import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    private Properties map;

    @BeforeEach
    void setUp() {
        map = Config.getAppConfig();
    }

    @Test
    @DisplayName("Should return true if properties is no empty")
    void shouldReturnTrueIfPropertiesIsNoEmpty() {
        boolean isEmpty = map.isEmpty();
        assertFalse(isEmpty, "Properties should be no empty");
    }

    @Test
    @DisplayName("Should return true if builder is no empty")
    void shouldReturnTrueIfBuilderIsNoEmpty() {
        StringBuilder builder = Table.getTable(map);
        boolean isEmpty = builder.isEmpty();
        assertFalse(isEmpty, "Builder should be no empty");
    }

}