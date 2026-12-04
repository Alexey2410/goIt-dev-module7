package org.goit.database;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.goit.Constants;
import org.goit.properties.DbProperties;
import java.sql.SQLException;
import java.sql.Statement;
import java.lang.reflect.InvocationTargetException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class Database {

    private static Logger logger = LogManager.getLogger(Database.class);

    private static Connection connection;

    private static Database instance = new Database();

    public static Database getInstance() {
        return instance;
    }

    public static Connection getConnection() {
        return connection;
    }

    private Database() {
        //default in use H2
        try {
            connection = createConnection();
        } catch (SQLException e) {
            logger.error(e.getMessage());
        }
    }

    public Connection createConnection() throws SQLException {
        //jdbc:h2:~/test
        String url = new StringBuilder("jdbc:")
                .append(DbProperties.getInstance().getProperty(Constants.PROPERTY_H2_DB_HOST))
                .append(":")
                .append(DbProperties.getInstance().getProperty(Constants.PROPERTY_H2_DB_DATABASE))
                .toString();
        return DriverManager.getConnection(url,
                DbProperties.getInstance().getProperty(Constants.PROPERTY_H2_DB_USER),
                DbProperties.getInstance().getProperty(Constants.PROPERTY_H2_DB_PASSWORD));
    }

    public static void executeSqlBatches(List<String> sqlStatements, int batchSize)
            throws SQLException {
        int count = 0;
        Statement statement = connection.createStatement();

        for (String sql : sqlStatements) {
            statement.addBatch(sql);
            count++;

            if (count % batchSize == 0) {
                logger.info("Executing batch");
                statement.executeBatch();
                statement.clearBatch();
            }
        }
        if (count % batchSize != 0) {
            statement.executeBatch();
        }
        connection.commit();
    }

    public void closeConnection() throws Exception {
        try {
            connection.close();
        } catch (SQLException ex) {
            logger.error(ex.getMessage());
            throw new Exception(ex.getMessage());
        }
    }

    public <T> List<T> executeQuery(List<String> sqlStatements, Class<?> clazz) {
        List<T> objList = new ArrayList<T>();
        T obj = null;
        try (Statement statement = connection.createStatement()) {
            for (String query : sqlStatements) {
                ResultSet rs = statement.executeQuery(query);

                while (rs.next()) {
                    obj = (T) clazz.getConstructor(ResultSet.class).newInstance(rs);
                    objList.add(obj);
                }
            }
            return objList;
        } catch (SQLException ex) {
            logger.error(ex.getMessage());
            return objList;
        } catch (InvocationTargetException e) {
            logger.error(e.getMessage());
            return objList;
        } catch (InstantiationException e) {
            logger.error(e.getMessage());
            return objList;
        } catch (IllegalAccessException e) {
            logger.error(e.getMessage());
            return objList;
        } catch (NoSuchMethodException e) {
            logger.error(e.getMessage());
            return objList;
        }
    }
}

