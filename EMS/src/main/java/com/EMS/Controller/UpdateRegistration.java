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

@WebServlet("/UpdateRegistration")
public class UpdateRegistration extends HttpServlet {
	private static final long serialVersionUID = 1L;
//	private static final int ParseInteger = null;
       
    public UpdateRegistration() {
        super();
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	  try {
	int Id = Integer.parseInt( (String) request.getParameter("Id"));
	DBServiceImpl service = new DBServiceImpl();
	service.ConnectDB();
	
	ResultSet result = service.GetRegistrationById(Id);
	
	int registrationid = 0;
	String name = null;
	String course = null;
	String email = null;
	String mobile = null;
	if(result.next()) {
		registrationid = result.getInt(1);
		name = result.getString(2);
		course = result.getString(3);
		email = result.getString(4);
		mobile = result.getString(5);
	}
	request.setAttribute("Id",registrationid);
	request.setAttribute("name",name);
	request.setAttribute("course",course);
	request.setAttribute("email",email);
	request.setAttribute("mobile",mobile);
	
	
	RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/View/UpdateRegistration.jsp");
	rd.forward(request, response);
	
	
	  }catch(Exception e) {
		  e.printStackTrace();
	  }
	
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	try {
		HttpSession session = request.getSession(false);
		String emailid = (String)session.getAttribute("email");
		if(emailid != null) {
		int id = Integer.parseInt(request.getParameter("Id"));
	String name = request.getParameter("name");
	String course = request.getParameter("course");
	String email = request.getParameter("email");
	String mobile = request.getParameter("mobile");
	
	DBServiceImpl service = new DBServiceImpl();
	service.ConnectDB();
	service.updateRegisterData(id,name,course,email,mobile);
	
//	HttpSession session = request.getSession(false);
//	String emailid = (String)session.getAttribute("email");
	
	ResultSet result = service.Getdatabyemail(emailid);
	int userId =0;
	if(result.next()) {
		userId = result.getInt(1);
	}
	
	ResultSet getRegistrationByUser = service.GetRegistrationByUser(userId);
	request.setAttribute("registrationData", getRegistrationByUser);
	
	RequestDispatcher rd = request.getRequestDispatcher("/WEB-INF/View/Registrationdata.jsp");
	rd.forward(request, response);
	
		}else{
			RequestDispatcher rd = request.getRequestDispatcher("Index.jsp");
		      rd.forward(request, response);
		}
	
	}catch(Exception e) {
		e.printStackTrace();
		}
	}

}
