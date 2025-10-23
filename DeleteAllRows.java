package com.codegnan.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class DeleteAllRows {
	static final String jdbc_url="jdbc:mysql://localhost:3306/jfs_30";
	static final String userName = "root";
	static final String password = "root";

	public static void main(String[] args) {
		// DELETE SINGLE RECOED WITHOUT SCANNER CLASS
		/*try (Connection connection = DriverManager.getConnection(jdbc_url, userName, password); 
				Statement statement = connection.createStatement()) {
					String sql = "DELETE FROM EMPLOYEE WHERE ENO = 333";
					statement.executeUpdate(sql);
					System.out.println("Row is DELETED Successfully");
				}catch (SQLException e) {
					e.printStackTrace();
				}*/

		// DELETE SINGLE RECORD INPUT FROM END USER
		/*try (Connection connection = DriverManager.getConnection(jdbc_url, userName, password); 
				Statement statement = connection.createStatement()){
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Employee Number: ");
			int ENO = sc.nextInt();

			String deleteSql = "DELETE FROM EMPLOYEE WHERE ENO = " + ENO; 
			int rowsAffected = statement.executeUpdate(deleteSql);
			if(rowsAffected == 1) {
				System.out.println("Records deleted Successfully");
			}else {
				System.out.println("Failed To delete Records In DataBase" + ENO);
			}
			sc.close();
		}catch(SQLException e) {
			e.printStackTrace();
		}*/
		
		// DELERE MULTI-RECODS FROM END USER INPUT
		try (Connection connection = DriverManager.getConnection(jdbc_url, userName, password);
						Statement statement = connection.createStatement()) {
					Scanner sc = new Scanner(System.in);
					System.out.println("Enter No Of Records To Delete: ");
					int NoOfRecords = sc.nextInt();
					for (int i = 0; i < NoOfRecords; i++) {
						System.out.println("Enter Details For records: " + (i+1));
						System.out.println("Enter Employee Number: ");
						int ENO = sc.nextInt();
						String deleteSql = "DELETE FROM EMPLOYEE WHERE ENO = " + ENO;
						int rowsAffected = statement.executeUpdate(deleteSql);
						if (rowsAffected == 1) {
							System.out.println("Records deleted Successfully");
						} else {
							System.out.println("Failed To delete Record Doesn't Exists " + ENO);
						}
					}
					sc.close();
				} catch (SQLException e) {
					e.printStackTrace();
				}

}
}
