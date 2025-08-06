package com.EMS.Controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.ResultSet;

import com.EMS.Service.DBServiceImpl;

@WebServlet("/DeleteRegistration")
public class DeleteRegistration extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public DeleteRegistration() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	try {
		HttpSession session = request.getSession(false);
		String email = (String)session.getAttribute("email");
		if(email != null) {
	String Reg_email = request.getParameter("email");
	DBServiceImpl service = new DBServiceImpl();
//	System.out.println("hello");
//	System.out.println(Reg_email);
	service.ConnectDB();
	service.deleteRegistration(Reg_email);
	
	
	
	ResultSet result = service.Getdatabyemail(email);
	int userId = 0;
	if(result.next()) {
		userId = result.getInt(1);
	}
	
	ResultSet registrationData = service.GetRegistrationByUser(userId);
	request.setAttribute("registrationData", registrationData);
	RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/View/Registrationdata.jsp");
	rd.forward(request, response);
	
	
		}else {
			RequestDispatcher rd = request.getRequestDispatcher("Index.jsp");
		      rd.forward(request, response);
		}
	}catch(Exception e) {
		e.printStackTrace();
	}
	
	
	
	
	
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
	}

}
