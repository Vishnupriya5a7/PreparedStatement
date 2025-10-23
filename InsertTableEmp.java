package com.codegnan.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;


public class InsertTableEmp {
	static final String jdbc_url="jdbc:mysql://localhost:3306/jfs_30";
	static final String userName = "root";
	static final String password = "root";

	public static void main(String[] args) {
		try(Connection connection = DriverManager.getConnection(jdbc_url,userName,password);
				Statement statement=connection.createStatement()){
			
			//using scanner class......
			Scanner sc=new Scanner(System.in);
			System.out.println("Enter number of records to insert: ");
			int numberofRecords=sc.nextInt();			
			for(int i=0;i<=numberofRecords;i++){
				System.out.println("Enter details of Record: "+(i+1));
			System.out.println("Enter Employee Number: ");
			int ENo=sc.nextInt();
			System.out.println("Enter Employee Name: ");
			String EName=sc.next();
			System.out.println("Enter Employee Salary: ");
			double ESal=sc.nextDouble();
			System.out.println("Enter Employee Address: ");
			String EAddress=sc.next();
			String insertSql="insert into Employee(ENo,EName,ESal,EAddress)"
					+ "values("+ENo+",'" + EName + "',"
						+ESal + ",'" + EAddress+"')";
			
			//directly....
			/*String insertSql="insert into Employee(Eno,Ename,Esal,Eaddress)"
					+ "values(111,'Vishnu',20000)";*/
			int rowsAffected = statement.executeUpdate(insertSql);
			if(rowsAffected == 1) {
				System.out.println("Record "+(i+1)+" Inserted Successfully....");
//				System.out.println("Record Inserted Successfully....");
			} else {
				System.out.println("Failed to insert record!!!");
			}
		}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
