<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.sql.ResultSet" %>
<%@ include file="menu.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Registration Data</title>
</head>
<body>
	<form>
		<table>
			<tr>
				<th>User ID</th>
				<th>Name</th>
				<th>Course</th>
				<th>email ID</th>
				<th>Mobile No</th>
			</tr>
		

<%
 ResultSet res = (ResultSet) request.getAttribute("registrationData");
	 while(res.next() ){ %>
		 
	<tr>
		<td><%= res.getInt(1) %></td>
		<td><%= res.getString(2) %></td>
		<td><%= res.getString(3) %></td>
		<td><%= res.getString(4) %></td>
		<td><%= res.getString(5) %></td>
		  <td>
		<a href="DeleteRegistration?email=<%=res.getString(4)%>">Delete</a>
		  </td>
		  <td>
		<a href="UpdateRegistration?Id=<%=res.getInt(1)%>">Update</a>
		  </td>
	</tr> 
		 
		 
	 <%}%>
</table>

	</form>
</body>
</html>