package org.goit.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.goit.database.Database;
import org.goit.statement.NewClientCsvStatement;
import org.goit.statement.NewPreparedStatementProcessor;
import org.goit.statement.NewProjectWorkerCsvStatement;
import org.goit.statement.NewWorkerCsvStatement;
import org.goit.statement.NewProjectCsvStatement;

public class NewDatabasePopulateService {

    private static Logger logger = LogManager.getLogger(NewDatabasePopulateService.class);

    public static void main(String[] args) {

        Database database = Database.getInstance();
        NewPreparedStatementProcessor processor = new NewPreparedStatementProcessor();
        try {
            processor.process(new NewWorkerCsvStatement(), Database.getConnection());
            processor.process(new NewClientCsvStatement(), Database.getConnection());
            processor.process(new NewProjectCsvStatement(), Database.getConnection());
            processor.process(new NewProjectWorkerCsvStatement(), Database.getConnection());

        } catch (Exception e) {
            logger.error(e.getMessage());
            throw new RuntimeException(e);
        } finally {
            try {
                database.closeConnection();
            } catch (Exception e) {
                logger.error(e.getMessage());
                throw new RuntimeException(e);
            }
        }
    }

}
