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


@WebServlet("/ReadRegistration")
public class ReadRegistration extends HttpServlet {
	private static final long serialVersionUID = 1L;
    public ReadRegistration() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		try {
			HttpSession session = request.getSession(false);
			 String email = (String)session.getAttribute("email");
			 
			if(email!=null) {

			 
			 DBServiceImpl service = new DBServiceImpl();
			 service.ConnectDB();
			ResultSet result =  service.Getdatabyemail(email);
			
			int userid = 0 ;
			if(result.next()) {
				userid = result.getInt(1);
			}
		
			ResultSet registrationData = service.GetRegistrationByUser(userid);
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

//	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
	
	}

}
