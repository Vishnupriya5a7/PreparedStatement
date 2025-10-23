package com.codegnan.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DropTable {
	//static final String driver_name="com.mysql.cj.jdbc.Driver";(Optional)
	static final String jdbc_url="jdbc:mysql://localhost:3306/jfs_30";
	static final String userName = "root";
	static final String password = "root";

	public static void main(String[] args) {
		try(Connection connection = DriverManager.getConnection(jdbc_url,userName,password);
				Statement statement=connection.createStatement()){
			String sql="drop table if exists Employee";
			statement.executeUpdate(sql);
			System.out.println("Table Deleted Successfully....");
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
