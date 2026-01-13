<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>anything</title>
</head>
<%!
String c = "white";

%>
<%
if(request.getParameter("btn")!= null){
	c = request.getParameter("color");
}
%>

<body bgcolor='<%=c%>'>
 <form action="first.jsp">
  Enter Color : <input type="text" name="color" >
  <input type="submit" name="btn" >
  
  
 </form>
</body>
</html>