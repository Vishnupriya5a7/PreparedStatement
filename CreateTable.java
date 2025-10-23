package com.codegnan.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateTable {
	static final String driver_name="com.mysql.cj.jdbc.Driver";
	static final String jdbc_url="jdbc:mysql://localhost:3306/jfs_30";
	static final String userName = "root";
	static final String password = "root";
	public static void main(String[] args) throws SQLException {
		Connection connection = null;
		Statement statement = null;
		try {
			//1.Load and Register the Driver...... 
			Class.forName(driver_name);
			//2.Establish connection to DataBase......
			connection=DriverManager.getConnection(jdbc_url,userName,password);
			//3.Create Statement
			statement=connection.createStatement();
			
			String sqlQuery="create table if not exists Employee("
					+ "ENo int auto_increment primary key,"
						+ "EName varchar(100),"
							+ "ESal decimal(10,2),"
								+ "EAddress varchar(50)"+")";
			//4.Send our SQL Query to the DataBase.......
			statement.execute(sqlQuery);
			
			System.out.println("Table Created Successfully....");
			
		} catch(ClassNotFoundException e) {
			e.printStackTrace();
		} catch(SQLException e) {
			e.printStackTrace();
		}finally {
			if(statement!=null) {
				try {
					statement.close();
				}catch(SQLException e) {
					e.printStackTrace();
				}
			}
			//6.Close the connection......
			if(connection!=null) {
				try {
					connection.close();
				}catch(SQLException e) {
					e.printStackTrace();
				}
			}
		}
		
	}

}
