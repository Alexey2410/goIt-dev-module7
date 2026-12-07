package org.goit.database;

import org.goit.dto.LongestProject;
import org.goit.dto.MaxProjectCountClient;
import org.goit.dto.MaxSalaryWorker;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterAll;
import java.util.List;

public class DatabaseTest {

    private static Database database;

    //    @BeforeEach
    @BeforeAll
    static void before(){
         database = Database.getInstance();
    }

    @Test
    void executeQueryLongestProjectTest() {
        LongestProject longestProject = new LongestProject(8, 11);
        List<LongestProject> result = database.executeQuery(
                List.of("SELECT id, MOD(DATEDIFF('MONTH', start_date, finish_date), 12) AS duration_months\n"
                + "FROM project\n"
                + "where MOD(DATEDIFF('MONTH', start_date, finish_date), 12) = "
                + "(SELECT max(MOD(DATEDIFF('MONTH', start_date, finish_date), 12))\n"
                + " FROM project)"), LongestProject.class);

        Assertions.assertEquals(longestProject.getId(),result.get(0).getId());
    }

    @Test
    void executeQueryMaxProjectCountClientTest() {
        MaxProjectCountClient maxProjectCountClient = new MaxProjectCountClient("Men.com", 3);
        List<MaxProjectCountClient> result = database.executeQuery(
                List.of("select c.name, countClient.projectcount from (select project.client_id as clientId, count(project.id) as projectCount "
                + "from client, project where client.id = project.client_id group by project.client_id) as countClient,"
                + " client c where countClient.clientid = c.id and countClient.projectcount "
                + "= (select max(cnt) from ( select count(*) as cnt from project group by client_id ))"),
                MaxProjectCountClient.class);

        Assertions.assertEquals(2, result.size());
        Assertions.assertEquals(maxProjectCountClient.getName(), result.get(1).getName());
    }

    @Test
    void executeQueryMaxSalaryWorkerTest() {
        MaxSalaryWorker maxSalaryWorker = new MaxSalaryWorker("Billy Herrington", 15000);
        List<MaxSalaryWorker> result = database.executeQuery(
                List.of("select name, salary from worker where salary = ( select max(salary) from worker)"),
                MaxSalaryWorker.class);

        Assertions.assertEquals(1, result.size());
        Assertions.assertEquals(maxSalaryWorker.getName(), result.get(0).getName());
    }

    //    @AfterEach
    @AfterAll
    static void after() {
        try {
            database.closeConnection();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
