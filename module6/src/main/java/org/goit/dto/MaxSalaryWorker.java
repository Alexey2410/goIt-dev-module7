package org.goit.dto;

import java.sql.ResultSet;
import java.sql.SQLException;

public class MaxSalaryWorker {

    private String name;
    private double salary;

    public MaxSalaryWorker() {
    }

    public MaxSalaryWorker(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    public MaxSalaryWorker(ResultSet rs) throws SQLException {
        this.salary = rs.getInt("salary");
        this.name = rs.getString("name");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "MaxSalaryWorker{"
                 + "name='" + name + '\''
                 + ", salary=" + salary
                 + '}';
    }
}
