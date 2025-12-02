package com.internshala.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class jdbc_connect {
     
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		     try {
		    Class.forName("com.mysql.cj.jdbc.Driver");
		    //connection string->mysql
		    //database url - uniform resourse locator,db name,location
		    Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_mgmt","root","mvuniverse");
		    Statement smt = con.createStatement();
		    smt.executeUpdate("create table employee(eno int,ename varchar(30),esal int)");
		    System.out.println("Table created successfully");
		    con.close();
		     }
		     catch(Exception e) {
		    	 System.out.println(e);
		     }
			}

		}
	


