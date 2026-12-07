package org.goit.reader;

import org.goit.Constants;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;

public class ScriptReaderTest {

    @Test
    void readerMaxSalaryWorkerSqlTest() {
        String espectedsql = "select name, salary from worker where salary = ( "
                + "select max(salary) from worker); ";
        List<String> result = new ArrayList<>();
        try {
            result = ScriptReader.parseSqlScript(Constants.SQL_MAX_SALARY_WORKER);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        Assertions.assertEquals(espectedsql, result.get(0));
    }
}
