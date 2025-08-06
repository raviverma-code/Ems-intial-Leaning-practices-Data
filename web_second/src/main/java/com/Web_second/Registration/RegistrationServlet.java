package com.Web_second.Registration;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

/**
 * Servlet implementation class RegistrationServlet
 */
@WebServlet("/RegistrationServlet")
public class RegistrationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public RegistrationServlet() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	//	response.getWriter().append("Served at: ").append(request.getContextPath());
//		PrintWriter out = response.getWriter();
//		out.println("thanks for registration");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		PrintWriter out = response.getWriter();
		out.println("thanks for registration");
		
		
		String rollNo = request.getParameter("Roll_no");
		String name = request.getParameter("Name");
		String fatherName = request.getParameter("Father_name");
		String motherName = request.getParameter("Mother_name");
		String mobileNo = request.getParameter("Mobile_no");
		String emailId = request.getParameter("Email_id");
//		System.out.println(rollNo);
//		System.out.println(name);
//		System.out.println(emailId);
//		System.out.println(mobileNo);

		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/youtube","root","@Utkarsh123");
		Statement stmnt = con.createStatement();
		stmnt.executeUpdate("insert into student values('"+rollNo+"','"+name+"','"+fatherName+"','"+motherName+"','"+mobileNo+"','"+emailId+"')");
		con.close();
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
