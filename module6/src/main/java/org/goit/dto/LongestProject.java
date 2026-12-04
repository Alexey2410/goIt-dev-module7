package org.goit.dto;

import java.sql.ResultSet;
import java.sql.SQLException;

public class LongestProject {

    private int id;
    private int durationMonths;

    public LongestProject() {
    }

    public LongestProject(int id, int durationMonths) {
        this.id = id;
        this.durationMonths = durationMonths;
    }

    public LongestProject(ResultSet rs) throws SQLException {
        this.durationMonths = rs.getInt("duration_months");
        this.id = rs.getInt("id");
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getDurationMonths() {
        return durationMonths;
    }

    public void setDurationMonths(int durationMonths) {
        this.durationMonths = durationMonths;
    }

    @Override
    public String toString() {
        return "LongestProject{"
                 + "id=" + id
                 + ", durationMonths=" + durationMonths
                 + '}';
    }
}
