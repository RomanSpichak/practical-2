package com.shpp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.File;

import static com.shpp.Constants.APP_PROPS;
import static org.junit.jupiter.api.Assertions.*;


class ReaderTest {

    @Test
    @DisplayName("Return true if external file exists")
    void returnTrueIfExternalFileExistsTest() {
        assertTrue(new File(APP_PROPS).exists(), "The external file not exist");
    }

    @Test
    @DisplayName("Return true if internal file not null")
    void returnTrueIfInternalFileNotNullTest() {
        assertNotNull(App.class.getClassLoader().getResourceAsStream(APP_PROPS),
                "The internal file is not found");
    }

    @Test
    @DisplayName("Return true if properties not null")
    void returnTrueIfPropertiesNotNullTest() {
        assertNotNull(Reader.getProperties(),
                "The properties in Null");
    }

    @Test
    @DisplayName("Return NullPointerException if properties is null")
    void returnExceptionIfPropertiesIsNull() {
        assertThrows(NullPointerException.class,
                () -> Reader.getConfig(null));
    }

    @Test
    @DisplayName("Return true if app support Cyrillic")
    void returnTrueIfAppSupportCyrillicTest() {
        Config config = Reader.getConfig(Reader.getProperties());
        assertTrue(config.greeting().contains("Привіт"),
                "The app not support Cyrillic");
    }

}
