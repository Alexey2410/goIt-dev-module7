package org.goit.properties;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class DbProperties {

    private static Logger logger = LogManager.getLogger(DbProperties.class);
    private static DbProperties instance = new DbProperties();
    private Properties appProps;

    private DbProperties() {
        try (InputStream input = DbProperties.class.getClassLoader()
                .getResourceAsStream("application.properties")) {

            appProps = new Properties();

            if (input == null) {
                logger.warn("Sorry, unable to find application.properties");
                return;
            }

            appProps.load(input);

        } catch (IOException ex) {
            logger.warn(ex.getMessage());
        }
    }

    public static DbProperties getInstance() {
        return instance;
    }

    public String getProperty(String key) {
        return appProps.getProperty(key);
    }

}
