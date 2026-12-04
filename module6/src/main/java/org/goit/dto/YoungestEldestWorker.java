package org.goit.dto;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;

public class YoungestEldestWorker {
    private String type;
    private LocalDate birthday;

    public YoungestEldestWorker(String type, LocalDate birthday) {
        this.type = type;
        this.birthday = birthday;
    }

    public YoungestEldestWorker() {
    }

    public YoungestEldestWorker(ResultSet rs) throws SQLException {
        this.birthday = LocalDate.parse(rs.getString("birthday"));
        this.type = rs.getString("type");
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    @Override
    public String toString() {
        return "YoungestEldestWorker{"
                + "type='" + type + '\''
                + ", birthday=" + birthday
                + '}';
    }
}
