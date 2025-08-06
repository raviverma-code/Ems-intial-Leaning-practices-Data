package com.EMS.Service;

import java.sql.*;


public class DBServiceImpl implements DBService {
	private Connection con;
	private Statement stmnt;

	@Override
	public void ConnectDB() {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/emsdb", "root", "@Utkarsh123");
			stmnt = con.createStatement();
		} catch (Exception e) {

			e.printStackTrace();
		}
	}

	@Override
	public boolean LoginVerify(String email, String password) {
		try {
			ResultSet result = stmnt.executeQuery("select * from user where email='" + email + "' and password = '" + password + "'");
			return result.next();

		} catch (Exception e) {
			e.printStackTrace();
		}

		return false;
	}

	@Override
	public ResultSet Getdatabyemail(String email) {
		
		try {
		ResultSet result = stmnt.executeQuery("SELECT * FROM user where email='"+email+"'");
		return result ;
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		return null;
	}

	@Override
	public void createRegistration(String name, String course, String email_id, String mobile, int user_id) {
    try {
		stmnt.executeUpdate("Insert into registration(name ,course ,email , mobile , user_id) values('"+name+"','"+course+"','"+email_id+"','"+mobile+"','"+user_id+"')");
		
	}catch(Exception e) {
		e.printStackTrace();
	}
	}
    
	@Override
	public ResultSet GetRegistrationByUser(int userid) {
		try {
		ResultSet result = 	stmnt.executeQuery("select * from registration where user_id= '"+userid+ "'");
		return result ;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public void deleteRegistration(String email) {
		try{
			stmnt.executeUpdate("delete from registration where email='"+email+"'");
		
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	@Override
	public ResultSet GetRegistrationById(int id) {
		try {
		ResultSet result = 	stmnt.executeQuery("select * from registration where id= '"+id+ "'");
		return result ;
		}catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	@Override
	public void updateRegisterData(int id, String name, String course, String email, String mobile) {
    try {
		stmnt.executeUpdate("update registration set name ='"+name+"', course='"+course+"' ,email='"+email+"' ,mobile='"+mobile+"' where id = '"+id+"'");		
	}catch(Exception e) {
		e.printStackTrace();
	}
	}

}
