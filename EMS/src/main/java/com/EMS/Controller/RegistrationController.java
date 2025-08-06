package com.EMS.Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
//import java.io.PrintWriter;
import java.sql.ResultSet;

import com.EMS.Service.DBServiceImpl;

@WebServlet("/RegistrationController")
public class RegistrationController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public RegistrationController() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);
		String email = (String) session.getAttribute("email");
		
        if(email != null) {
		request.getRequestDispatcher("WEB-INF/View/Registration.jsp").forward(request, response);
	}else {
		RequestDispatcher rd = request.getRequestDispatcher("Index.jsp");
	      rd.forward(request, response);
	}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {

			HttpSession session = request.getSession(false);
			String email = (String) session.getAttribute("email");
			
            if(email != null) {
            	
			DBServiceImpl service = new DBServiceImpl();
			service.ConnectDB();
			ResultSet result = service.Getdatabyemail(email);

			int user_id = 0;
			if (result.next()) {
				user_id = result.getInt(1);
			}

			String name = request.getParameter("name");
			String course = request.getParameter("course");
			String email_id = request.getParameter("email");
			String mobile = request.getParameter("mobile");

			service.createRegistration(name, course, email_id, mobile, user_id);
			
			request.setAttribute("message", "Registration Sucessful !");
			RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/View/Registration.jsp");
			rd.forward(request, response);
}else {
	RequestDispatcher rd = request.getRequestDispatcher("Index.jsp");
      rd.forward(request, response);
}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
