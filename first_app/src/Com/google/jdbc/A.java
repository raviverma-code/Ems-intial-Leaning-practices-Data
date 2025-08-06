package Com.google.jdbc;

import java.sql.*;

public class A {

	public static void main(String[] args) {
		Connection con = null;
		try {
			// connect to database
			con = DriverManager.getConnection("jdbc:mysql://Localhost:3306/youtube", "root", "@Utkarsh123");
			// write & Execute
			Statement stmnt = con.createStatement();
			stmnt.executeUpdate(
					"create table Employee(EID varchar(100) ,Name varchar(100),salary varchar(100),Email varchar(100))");
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println(1);
		} finally {
			try {
				con.close();
			} catch (Exception f) {
				f.printStackTrace();
			}
		}

	}
}
