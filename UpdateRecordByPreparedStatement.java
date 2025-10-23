package com.codegnan.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class UpdateRecordByPreparedStatement {
    static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs_30";
    static final String userName = "root";
    static final String password = "root";

    public static void main(String[] args) {
        String updateQuery = "UPDATE employee SET EName = ? WHERE ENo = ?";

        try (
            Connection connection = DriverManager.getConnection(jdbc_url, userName, password);
            PreparedStatement pst = connection.prepareStatement(updateQuery)
        ) {
            // Set parameters (1 for EName, 2 for ENo)
            pst.setString(1, "Baby");  // New name
            pst.setInt(2, 666);        // Employee number to update

            int rowsAffected = pst.executeUpdate();

            if (rowsAffected == 1) {
                System.out.println("Record updated successfully!");
            } else if (rowsAffected == 0) {
                System.out.println("No record found with the given ENo.");
            } else {
                System.out.println(rowsAffected + " records updated.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
