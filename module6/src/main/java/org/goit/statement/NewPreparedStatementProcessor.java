package org.goit.statement;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.goit.reader.NewCsvReader;

import java.io.FileNotFoundException;
import java.sql.Connection;
import java.sql.SQLException;

public class NewPreparedStatementProcessor {

    private static Logger logger = LogManager.getLogger(NewPreparedStatementProcessor.class);

    public void process(NewCsvStatement newCsvStatement, Connection connection) {
        try {
            newCsvStatement.execute(connection,
                                    new NewCsvReader().readFile(newCsvStatement.getFileName())
            );
            connection.commit();
        } catch (SQLException e) {
            logger.error("Error while executing csv statement", e);

            try {
                connection.rollback();

            } catch (SQLException ex) {
                logger.error("Rollback failed: " + ex.getMessage());
            }
            throw new RuntimeException(e);
        } catch (FileNotFoundException e) {
            logger.error("Error while reading csv file", e);
            throw new RuntimeException(e);
        }
    }

}
