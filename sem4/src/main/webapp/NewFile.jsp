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
String n=request.getParameter("n");
String r=request.getParameter("r");
int m1=Integer.parseInt(request.getParameter("m1"));
int m2=Integer.parseInt(request.getParameter("m2"));
int m3=Integer.parseInt(request.getParameter("m3"));
int m4=Integer.parseInt(request.getParameter("m4"));
int m5=Integer.parseInt(request.getParameter("m5"));
int t=m1+m2+m3+m4+m5;
double p=t/5;
String rem;
if(p>50.0){
	rem="Pass";
}
else{
	rem="Fail";
}
%>

<h2>MARKSHEET</h2><br>
<h3> Name : <%=n %></h3><br>
<h3> Roll no : <%=r %></h3><br>
<h3> Total : <%=t %></h3><br>
<h3> Average : <%=p %></h3><br>
<h3> Remark : <%=rem %></h3><br>
</body>
</html>