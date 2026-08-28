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
String id=request.getParameter("eid");
String name=request.getParameter("ename");
String dept=request.getParameter("edept");
String sal=request.getParameter("esal");

double bp=Double.parseDouble(sal);
double hra=0.2*bp;
double gross=bp+hra;
double detection =gross*0.1;
double net= gross-detection; 
%>
<h1>Employee PaySlip</h1>
<h2>Basic Pay : </h2><%=bp %>
<h2>HRA: </h2><%=hra %>
<h2>Gross : </h2><%=gross %>
<h2>Detection : </h2><%=detection %>
<h2>Net Pay : </h2><%=net %>

</body>
</html>