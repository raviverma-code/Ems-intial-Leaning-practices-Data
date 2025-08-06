package com.web.reg;

import jakarta.servlet.ServletException;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
//import java.io.PrintWriter;
import java.sql.*;
import java.sql.DriverManager;

/**
 * Servlet implementation class RegistrationServlet
 */
@WebServlet("/DeleteRegServlet")
public class DeleteRegistrationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public DeleteRegistrationServlet() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		String Email = request.getParameter("email");
//		System.out.println(Name);
//		System.out.println(Email);
//		System.out.println(Mobile);
//		
		
		// Print successful sentance use chat gpt
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		out.println("<h2>delete Registration Successful thanks</h2>");
//		out.println("<p>Name: " + Name + "</p>");
		
		// insert all data in databases
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/youtube","root","@Utkarsh123");
		
		Statement stmnt = con.createStatement();
		stmnt.executeUpdate("delete from student where email = '"+Email+"'");
		
		con.close();
		
		}catch(Exception e){
			e.printStackTrace();
		}
	}

}
