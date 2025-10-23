package com.codegnan.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class UpdateAllRows {
	static final String jdbc_url="jdbc:mysql://localhost:3306/jfs_30";
	static final String userName = "root";
	static final String password = "root";

	public static void main(String[] args) {
		// Update Single Record Without Scanner Class
		/*try (Connection connection = DriverManager.getConnection(jdbc_url, userName, password);
						Statement statement = connection.createStatement()) {
					String updateSql = "UPDATE EMPLOYEE SET ESal = 85000 WHERE ENO = 222";
					int rowsAffected = statement.executeUpdate(updateSql);
					if (rowsAffected == 1) {
						System.out.println("Record Updated Successfully");
					} else {
						System.out.println("Failed To Update Record Into DataBase");
					}
				} catch (SQLException e) {
					e.printStackTrace();
				}*/


				
				// Update Single Record From End User
		try (Connection connection = DriverManager.getConnection(jdbc_url, userName, password);
						Statement statement = connection.createStatement()) {
					Scanner sc = new Scanner(System.in);
					System.out.println("Enter Employee Number: ");
					int ENO = sc.nextInt();
					sc.nextLine();
					System.out.println("Enter Employee Name: ");
					String ENAME = sc.next();
					String updateSql = "UPDATE EMPLOYEE SET ENAME ='" + ENAME + "' WHERE ENO =" + ENO;
					int rowsAffected = statement.executeUpdate(updateSql);
					if (rowsAffected == 1) {
						System.out.println("Record Updated Successfully");
					} else {
						System.out.println("Failed To Update Records Into DataBase" + ENO);
					}
					sc.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}


				// Update Multiple Records From End User
		/*try (Connection connection = DriverManager.getConnection(jdbc_url, userName, password);
						Statement statement = connection.createStatement()) {
					Scanner sc = new Scanner(System.in);
					System.out.println("Enter No Of Records Required: ");
					int NoOfRecords = sc.nextInt();
					for (int i = 0; i < NoOfRecords; i++) {
						System.out.println("Enter Details For records: " + (i + 1));
						System.out.println("Enter Employee Number: ");
						int ENO = sc.nextInt();
						sc.nextLine();
						System.out.println("Enter Employee Salary: ");
						String ESal = sc.next();
						String updateSql = "UPDATE EMPLOYEE SET ESal ='" + ESal + "' WHERE ENO =" + ENO;
						int rowsAffected = statement.executeUpdate(updateSql);
						if (rowsAffected == 1) {
							System.out.println("Record Updated Successfully");
						} else {
							System.out.println("Failed To Update Records Into DataBase" + ENO);
						}
					}
					sc.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}*/
			
	}

}
