package com.web.reg;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

/**
 * Servlet implementation class ReadRegistrationServlet
 */
@WebServlet("/ReadRegistrationServlet")
public class ReadRegistrationServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public ReadRegistrationServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		// response.getWriter().append("Served at: ").append(request.getContextPath());
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
	//	out.println("Hello Sir");
		out.println("<table border = '1' >");
		out.println("<tr>");
		
		out.println("<th>");
		out.print("EID");
		out.println("</th>");
		
		out.println("<th>");
		out.print("Name");
		out.println("</th>");
		
		out.println("<th>");
		out.print("Salery");
		out.println("</th>");
		out.println("</tr>");
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/youtube", "root", "@Utkarsh123");

			Statement stmnt = con.createStatement();
			ResultSet result = stmnt.executeQuery("select * from student");

			while (result.next()) {
				out.println("<tr>");

				out.println("<td>");
				out.print(result.getString(1));
				out.println("</td>");
				
				out.println("<td>");
				out.print(result.getString(2));
				out.println("</td>");
				
				out.println("<td>");
				out.print(result.getString(3));
				out.println("</td>");
				out.println("<tr>");

			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		out.println("</table>");

	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
