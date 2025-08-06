<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.sql.ResultSet"%>
<%@ include file="menu.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Update Registration Data</title>
</head>
<body>
	<H2>Update Register data here...</H2>
	<form action="UpdateRegistration" method="Post">
		<pre>
			ID<input type="text" name="Id" value="<%=request.getAttribute("Id")%>" readonly />
			Name<input type="text" name="name" value="<%=request.getAttribute("name")%>" />
			Course<input type="text" name="course" value="<%=request.getAttribute("course")%>" />
			Email<input type="text" name="email" value="<%=request.getAttribute("email")%>" />
			Mobile<input type="text" name="mobile" value="<%=request.getAttribute("mobile")%>" />
				<input type="submit" value="update"/>
       </pre>

	</form>
</body>
</html>