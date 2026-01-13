<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" errorPage="Error.jsp"%>
    
<%
	int number=0;
	String numParam = request.getParameter("no");
	if (numParam != null && !numParam.isEmpty()) {
	    number = Integer.parseInt(numParam);
	}
	
	String button = null;
	if(!"button".isEmpty()){
		button = request.getParameter("button");
	}
	
	if("+5".equals(button)){
		number = number+5;
	}

	if("-10".equals(button)){
		number = number-10;
		
	}
	
%>    
    
    
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="Plusfiveminusten.jsp" method="get">
	<input type="number" name="no" value='<%= number %>'> <br>
	<input type="submit" value="+5" name="button" >
	<input type="submit" value="-10" name="button">
</form>
</body>
</html>