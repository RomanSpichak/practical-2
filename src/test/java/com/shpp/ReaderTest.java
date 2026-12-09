package com.shpp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.File;

import static com.shpp.Constants.APP_PROPS;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;


class ReaderTest {

    @Test
    @DisplayName("Return true if external file exists")
    void returnTrueIfExternalFileExistsTest() {
        assertTrue(new File(APP_PROPS).exists(),
                "The external file not exist");
    }

    @Test
    @DisplayName("Return true if internal file not null")
    void returnTrueIfInternalFileNotNullTest() {
        assertNotNull(App.class.getClassLoader().getResourceAsStream(APP_PROPS),
                "The internal file is not found");
    }

    @Test
    @DisplayName("Return true if app support Cyrillic")
    void returnTrueIfAppSupportCyrillicTest() {
        assertTrue(Reader.getConfig().greeting().toLowerCase()
                .contains("Привіт".toLowerCase()));
    }

}