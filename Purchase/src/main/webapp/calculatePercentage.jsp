<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Result</h2>
<% 
String Sname = request.getParameter("Sname");
int S1 = Integer.parseInt(request.getParameter("S1"));
int S2 = Integer.parseInt(request.getParameter("S2"));
int S3 = Integer.parseInt(request.getParameter("S3"));
int totalMarks= S1+S2+S3;
double percentage = (totalMarks/3);

%>
<p> Sname : <%= Sname %></p>
<p> TotalMarks : <%= totalMarks %></p>
<p> Percentage : <%= percentage %></p>
<% 
if (percentage >=75){
%>
	<p> Remark : Excellent! </p>
<%
}

%>
	
</body>
</html>