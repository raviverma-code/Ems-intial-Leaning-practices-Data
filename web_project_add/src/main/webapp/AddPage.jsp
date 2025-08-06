<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Add two Number</h2>
<form action ="AddController" method = "post">
Number 1<input type="text" name="num1"/>
Number 2<input type="text" name="num2"/>
<input type="submit"value="add">


<%

out.println(request.getAttribute("result"));
%>
</form>
</body>
</html>