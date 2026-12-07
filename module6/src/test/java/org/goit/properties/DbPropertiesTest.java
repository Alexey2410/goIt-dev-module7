package org.goit.properties;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DbPropertiesTest {

    private DbProperties properties;

    @BeforeEach
     void before() {
        properties = DbProperties.getInstance();
    }

    @Test
    void propertyPostgresDbTest() {
        String result = properties.getProperty("postgres.db.host");
        Assertions.assertEquals("localhost", result);
    }

    @Test
    void propertyH2DatabseTest() {
        String result = properties.getProperty("h2.db.database");
        Assertions.assertEquals("./test", result);
    }

}
