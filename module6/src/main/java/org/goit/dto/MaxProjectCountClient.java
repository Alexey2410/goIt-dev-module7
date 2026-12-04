package org.goit.dto;

import java.sql.ResultSet;
import java.sql.SQLException;

public class MaxProjectCountClient {
    private String name;
    private int projectCount;

    public MaxProjectCountClient(String name, int projectCount) {
        this.name = name;
        this.projectCount = projectCount;
    }

    public MaxProjectCountClient(ResultSet rs) throws SQLException {
        this.projectCount = rs.getInt("projectCount");
        this.name = rs.getString("name");
    }

    public MaxProjectCountClient() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getProjectCount() {
        return projectCount;
    }

    public void setProjectCount(int projectCount) {
        this.projectCount = projectCount;
    }

    @Override
    public String toString() {
        return "MaxProjectCountClient{"
                + "name='" + name + '\''
                + ", projectCount=" + projectCount
                + '}';
    }
}
