package org.goit.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.goit.Constants;
import org.goit.database.Database;
import org.goit.reader.ScriptReader;
import java.sql.SQLException;

@Deprecated
public class DatabasePopulateService {

    private static Logger logger = LogManager.getLogger(DatabasePopulateService.class);

    public static void main(String[] args) {

        Database database = Database.getInstance();

        try {
            database.executeSqlBatches(ScriptReader.parseSqlScript(Constants.SQL_POPULATE_DB), 20);
            database.closeConnection();
        } catch (SQLException e) {
            logger.error(e.getMessage());
        } catch (Exception e) {
            logger.error(e.getMessage());
            throw new RuntimeException(e);
        }
    }

}
