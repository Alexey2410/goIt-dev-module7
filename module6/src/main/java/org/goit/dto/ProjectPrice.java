package org.goit.dto;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ProjectPrice {
    private int id;
    private double price;

    public ProjectPrice(int id, double price) {
        this.id = id;
        this.price = price;
    }

    public ProjectPrice(ResultSet rs) throws SQLException {
        this.price = rs.getDouble("price");
        this.id = rs.getInt("projectId");
    }

    public ProjectPrice() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "ProjectPrice{"
                 + "id=" + id
                 + ", price=" + price
                 + '}';
    }
}
