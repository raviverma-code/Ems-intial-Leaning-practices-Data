package com.EMS.Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.EMS.Service.DBServiceImpl;

@WebServlet("/LoginController")
public class LoginController extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public LoginController() {
		super();
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		
		String email = request.getParameter("email");
		String password = request.getParameter("password");

		
		DBServiceImpl service = new DBServiceImpl();
		
		service.ConnectDB();
		boolean status = service.LoginVerify(email, password);
		
		if(status) {
			// iteration 2 *************************************************************************************
			HttpSession session = request.getSession(true);
			session.setAttribute("email",email);
			
			RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/View/Registration.jsp");
			rd.forward(request, response);
			//******************************************************************************************************
			
			
			
			
			
			
		}else {  //show error
			request.setAttribute("error","Invalid : email/password");
		RequestDispatcher rd =    request.getRequestDispatcher("Index.jsp");
		rd.forward(request, response);
		}
	}

}
