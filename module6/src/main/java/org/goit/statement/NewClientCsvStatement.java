package org.goit.statement;

import org.goit.Constants;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class NewClientCsvStatement implements NewCsvStatement {

    @Override
    public String getFileName() {
        return Constants.CSV_CLIENT_FILE;
    }

    @Override
    public void execute(Connection connection, List<List<String>> values) throws SQLException {
        PreparedStatement statement = connection.prepareStatement(Constants.SQL_CLIENT_TEMPLATE);
        connection.setAutoCommit(false);

        for (List<String> value : values) {
            int step = 1;
            statement.setInt(step, Integer.valueOf(value.get(step - 1)));
            step++;
            statement.setString(step, value.get(step - 1));

            statement.addBatch();
        }

        statement.executeBatch();
    }
}
