<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<%
	String number = request.getParameter("number");
	int num = 0;
	int permanentnum= 0;
	if(number!=null && !number.isEmpty()){
		num = Integer.parseInt(number);
	}
	int[] arr = new int [10];
	permanentnum = num;
	for(int i=0;i<10;i++){
		arr[i] = num%10;
		num= num/10;
	}
	int result=0;
	String button = request.getParameter("button");

	if(button!=null){
		int pos = Integer.parseInt(button);
		result= arr[pos-1];
		}
	String b = request.getParameter("b");
	if(b!=null){
		permanentnum = 0;
	}
	
	
%>    
    
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="Place.jsp" method="get">
	<input type="number"name="number" value=<%= permanentnum %>>
	<input type="submit" value ="reset" name="b"><br>
	<input type="number" value='<%= result %>' >
	<br>
	<input type="submit" name="button" value="10">
	 <input type="submit" name="button" value="9">
	 <input type="submit" name="button" value="8">
	 <input type="submit" name="button" value="7">
	 <input type="submit" name="button" value="6">
	 <input type="submit" name="button" value="5">
	 <input type="submit" name="button" value="4">
	 <input type="submit" name="button" value="3">
	 <input type="submit" name="button" value="2">
	 <input type="submit" name="button" value="1">
	

</form>
</body>
</html>