package org.goit.service;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.goit.Constants;
import org.goit.database.Database;
import org.goit.dto.LongestProject;
import org.goit.dto.MaxProjectCountClient;
import org.goit.dto.MaxSalaryWorker;
import org.goit.dto.ProjectPrice;
import org.goit.dto.YoungestEldestWorker;
import org.goit.reader.ScriptReader;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DatabaseQueryService {

    private static Logger logger = LogManager.getLogger(DatabaseQueryService.class);

    public static void main(String[] args) {
        List<MaxProjectCountClient> maxProjectCountClients =
                new DatabaseQueryService().findMaxProjectsClient();

        for (MaxProjectCountClient maxProjectCountClient : maxProjectCountClients) {
            logger.info(maxProjectCountClient);
        }

        List<LongestProject> longestProjects = new DatabaseQueryService().findLongestProjects();

        for (LongestProject longestProject : longestProjects) {
            logger.info(longestProject);
        }

        List<MaxSalaryWorker> maxSalaryWorkers = new DatabaseQueryService().findMaxSalaryWorker();

        for (MaxSalaryWorker maxSalaryWorker : maxSalaryWorkers) {
            logger.info(maxSalaryWorker);
        }

        List<YoungestEldestWorker> youngestEldestWorkers =
                new DatabaseQueryService().findYoungestEldestWorker();

        for (YoungestEldestWorker youngestEldestWorker : youngestEldestWorkers) {
            logger.info(youngestEldestWorker);
        }

        List<ProjectPrice> projectPrices = new DatabaseQueryService().findProjectPrice();

        for (ProjectPrice projectPrice : projectPrices) {
            logger.info(projectPrice);
        }
        try {
            Database.getInstance().closeConnection();
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
    }

    private List<MaxProjectCountClient> findMaxProjectsClient() {
        List<MaxProjectCountClient> clients = new ArrayList<>();

        Database database = Database.getInstance();

        try {
            clients = database
                    .executeQuery(
                            ScriptReader.parseSqlScript(Constants.SQL_MAX_PROJECTS_CLIENT),
                            MaxProjectCountClient.class);

        } catch (SQLException e) {
            logger.error(e.getMessage());
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
        return clients;
    }

    private List<LongestProject> findLongestProjects() {
        List<LongestProject> projects = new ArrayList<>();

        Database database = Database.getInstance();

        try {
            projects = database
                    .executeQuery(
                            ScriptReader.parseSqlScript(Constants.SQL_LONGEST_PROJECT),
                            LongestProject.class);

        } catch (SQLException e) {
            logger.error(e.getMessage());
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
        return projects;
    }

    private List<MaxSalaryWorker> findMaxSalaryWorker() {
        List<MaxSalaryWorker> projects = new ArrayList<>();

        Database database = Database.getInstance();

        try {
            projects = database
                    .executeQuery(
                            ScriptReader.parseSqlScript(Constants.SQL_MAX_SALARY_WORKER),
                            MaxSalaryWorker.class);

        } catch (SQLException e) {
            logger.error(e.getMessage());
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
        return projects;
    }

    private List<YoungestEldestWorker> findYoungestEldestWorker() {
        List<YoungestEldestWorker> youngestEldestWorkers = new ArrayList<>();

        Database database = Database.getInstance();

        try {
            youngestEldestWorkers = database
                    .executeQuery(
                            ScriptReader.parseSqlScript(Constants.SQL_YOUNGEST_ELDEST_WORKER),
                            YoungestEldestWorker.class);

        } catch (SQLException e) {
            logger.error(e.getMessage());
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
        return youngestEldestWorkers;
    }

    private List<ProjectPrice> findProjectPrice() {
        List<ProjectPrice> projectPrices = new ArrayList<>();

        Database database = Database.getInstance();

        try {
            projectPrices = database
                    .executeQuery(
                            ScriptReader.parseSqlScript(Constants.SQL_PROJECT_PRICE),
                            ProjectPrice.class);

        } catch (SQLException e) {
            logger.error(e.getMessage());
        } catch (Exception e) {
            logger.error(e.getMessage());
        }
        return projectPrices;
    }

}



