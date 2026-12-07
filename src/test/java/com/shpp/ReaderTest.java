package com.shpp;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.File;

import static com.shpp.Constants.APP_PROPS;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ReaderTest {


    @Test
    @DisplayName("Return external file exists")
    void returnExternalFileExists() {
        boolean isFileExist = new File(APP_PROPS).exists();
        assertTrue(isFileExist, "The external file not exist");
    }

    @Test
    @DisplayName("Should return greeting from external file")
    void returnGreetingFromExternalFile() {
        var config = Reader.getConfig();
        String expected = "Привіт з зовнішнього файлу";
        assertEquals(expected, config.greeting());
    }

    @Test
    @DisplayName("Return iunternal file not null")
    void returnInternalFileNotNull() {
        boolean isNotNull = App.class.getClassLoader().getResourceAsStream(APP_PROPS) != null;
        assertTrue(isNotNull, "The internal file is not found");
    }


}