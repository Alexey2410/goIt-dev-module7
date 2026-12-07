package org.goit.statement;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public interface NewCsvStatement {

    void execute(Connection connection, List<List<String>> values) throws SQLException;

    String getFileName();
}
