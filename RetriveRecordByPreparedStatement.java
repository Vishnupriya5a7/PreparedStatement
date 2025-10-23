package com.codegnan.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RetriveRecordByPreparedStatement {
	static final String jdbc_url = "jdbc:mysql://localhost:3306/jfs_30";
    static final String userName = "root";
    static final String password = "root";

    public static void main(String[] args) {
    	String sqlQuery = "select *from employee WHERE ENo = ?";
    try (
        Connection connection = DriverManager.getConnection(jdbc_url, userName, password);
        PreparedStatement pst = connection.prepareStatement(sqlQuery)) {
    	
        // Set parameters 
        pst.setInt(1, 111);  
        ResultSet rs=pst.executeQuery();
        
        
        if(rs.next()) {
        	System.out.println("Employee Details");
        	System.out.println("Employee Number: "+rs.getInt(1));
        	System.out.println("Employee Name: "+rs.getString(2));
        	System.out.println("Employee Salary: "+rs.getDouble(3));
        	System.out.println("Employee Address: "+rs.getString(4));
        }else {
        	System.out.println("No record found for Employee number");
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }
}

}
