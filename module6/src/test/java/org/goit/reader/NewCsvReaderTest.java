package org.goit.reader;

import org.goit.Constants;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class NewCsvReaderTest {

    @Test
    void readerClientCsvTest() {
        List<List<String>> result = new ArrayList<>();
        try {
            result = new NewCsvReader().readFile(Constants.CSV_CLIENT_FILE);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        Assertions.assertEquals(5, result.size());
        Assertions.assertEquals("Kink.com", result.get(2).get(1));
    }
}
