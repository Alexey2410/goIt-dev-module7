package org.goit;

public interface Constants {

    public static final String PROPERTY_H2_DB_HOST = "h2.db.host";
    public static final String PROPERTY_H2_DB_DATABASE = "h2.db.database";
    public static final String PROPERTY_H2_DB_USER = "h2.db.user";
    public static final String PROPERTY_H2_DB_PASSWORD = "h2.db.password";

    public static final String PROPERTY_POSTGRES_DB_HOST = "postgres.db.host";
    public static final String PROPERTY_POSTGRES_DB_PORT = "postgres.db.port";
    public static final String PROPERTY_POSTGRES_DB_DATABASE = "postgres.db.database";
    public static final String PROPERTY_POSTGRES_DB_USERNAME = "postgres.db.username";
    public static final String PROPERTY_POSTGRES_DB_PASSWORD = "postgres.db.password";

    public static final String PROPERTY_MYSQL_DB_HOST = "mysql.db.host";
    public static final String PROPERTY_MYSQL_DB_PORT = "mysql.db.port";
    public static final String PROPERTY_MYSQL_DB_DATABASE = "mysql.db.database";
    public static final String PROPERTY_MYSQL_DB_USERNAME = "mysql.db.username";
    public static final String PROPERTY_MYSQL_DB_PASSWORD = "mysql.db.password";

    public static final String SQL_INIT_DB = "src/main/resources/sql/init_db.sql";
    public static final String SQL_POPULATE_DB = "src/main/resources/sql/populate_db.sql";

    public static final String SQL_MAX_PROJECTS_CLIENT =
            "src/main/resources/sql/find_max_projects_client.sql";
    public static final String SQL_LONGEST_PROJECT =
            "src/main/resources/sql/find_longest_project.sql";
    public static final String SQL_MAX_SALARY_WORKER =
            "src/main/resources/sql/find_max_salary_worker.sql";
    public static final String SQL_YOUNGEST_ELDEST_WORKER =
            "src/main/resources/sql/find_youngest_eldest_workers.sql";

    public static final String SQL_PROJECT_PRICE =
            "src/main/resources/sql/print_project_prices.sql";

    public static final String SQL_WORKER_TEMPLATE = "INSERT INTO worker (ID, NAME, BIRTHDAY, LEVEL, SALARY)"
            + " VALUES (?, ?, ?, ?, ?)";
    public static final String SQL_CLIENT_TEMPLATE = "INSERT INTO client (ID, NAME) VALUES (?, ?)";
    public static final String SQL_PROJECT_TEMPLATE = "INSERT INTO project (ID, CLIENT_ID, START_DATE, FINISH_DATE) "
            + "VALUES (?, ?, ?, ?)";
    public static final String SQL_PROJECT_WORKER_TEMPLATE =
            "INSERT INTO project_worker (PROJECT_ID, WORKER_ID) VALUES (?, ?)";

    public static final String CSV_WORKER_FILE = "src/main/resources/csv/worker.csv";
    public static final String CSV_PROJECT_FILE = "src/main/resources/csv/project.csv";
    public static final String CSV_CLIENT_FILE = "src/main/resources/csv/client.csv";
    public static final String CSV_PROJECT_WORKER_FILE =
            "src/main/resources/csv/project_worker.csv";
}
