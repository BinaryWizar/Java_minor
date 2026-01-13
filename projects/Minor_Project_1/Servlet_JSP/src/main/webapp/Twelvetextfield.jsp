<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
    
<%
	String button = null;
	if(!"button".isEmpty()){
		button = request.getParameter("button");
	}
	int []sum = new int[5];
	if("add".equals(button)){
		for(int i=1; i<=4; i++){
			String val = request.getParameter("sum"+i);
			if (val == null || val.isEmpty()) {
		        sum[i] = 0;
		    } else {
		        sum[i] = Integer.parseInt(val);
		    }
			
		}
		int resultadd=0;
		resultadd = sum[1]+ sum[2]+sum[3]+ sum[4];
		out.println(resultadd);
		
		}
	int []subtract = new int[5];
	if("subtract".equals(button)){
		
	
		for(int i=1; i<=4; i++){
			String val = request.getParameter("subtract"+i);
			if (val == null || val.isEmpty()) {
		        subtract[i] = 0;
		    } else {
		        subtract[i] = Integer.parseInt(val);
		    }
			
		}
		int resultsub=0;
		resultsub = subtract[1]- subtract[2]-subtract[3]-subtract[4];
		out.println(resultsub);
		}
	
	if("multiply".equals(button)){
			
		int []multiply = new int[5];
		
		for(int i=1; i<=4; i++){
			String val = request.getParameter("multiply"+i);
			if (val == null || val.isEmpty()) {
		        multiply[i] = 0;
		    } else {
		        multiply[i] = Integer.parseInt(val);
		    }
			
		}
		int resultmul=0;
		resultmul = multiply[1]* multiply[2]* multiply[3]* multiply[4];
		out.println(resultmul);
		}

%>    
    
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<form action="Twelvetextfield.jsp" method="get">
		<input type="number" name="sum1">
		<input type="number" name="sum2">
		<input type="number" name="sum3">
		<input type="number" name="sum4">
		
		<input type="submit" value="add" name= "button">
		<br><br>
		
		<input type="number" name="subtract1">
		<input type="number" name="subtract2">
		<input type="number" name="subtract3">
		<input type="number" name="subtract4">
	
	<input type="submit" value="subtract" name="button">
	<br><br>
	<input type="number" name="multiply">
		<input type="number" name="multiply">
		<input type="number" name="multiply">
		<input type="number" name="multiply">
	
	<input type="submit" value="multiply" name="button">
	
	</form>
</body>
</html>