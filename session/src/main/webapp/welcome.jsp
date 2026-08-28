<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<%
String name=request.getParameter("user_name");
if(name!=null){
	session.setAttribute("user", name);
}else{
	response.sendRedirect("login.jsp");
}
%>
Welcome <%= name  %>>
<a href="logout.jsp">Logout</a>
</body>
</html>