<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>

<body>
	<h2>Login here...</h2>
	<form action="LoginController" method="Post">
		Email<input type="text" name="email" />
		Password<input type="password" name="password" />
		 <input type="submit" value="login" />

	</form>
	
	
	<%
	 String error = (String)request.getAttribute("error");
	if(error != null){
		out.println(error);
	}
	%>
</body>
</html>