

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/Operations")
public class Operations extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
  
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		
		//operation parameter handling
		String operation= "addition" ;
		if(!"operation".isEmpty() || "operation"!=null) {
		 operation = request.getParameter("operation");}
		
		//num1 and num2 parameter handling
		
		String number1="0";
		if(!"num1".isEmpty()) {
		 number1 = request.getParameter("num1");}
		Integer num1 = Integer.parseInt(number1);
		String number2="0";
		if(!"num2".isEmpty()) {
		 number2 = request.getParameter("num2");}
		Integer num2 = Integer.parseInt(number2);
		boolean emptyinputs= operation==null || operation.isBlank() ||  number1.isBlank() || number2.isBlank();
		if( emptyinputs) {
			response.sendRedirect("Operations");
	}
		//main logic starts here
		Integer result =0;
	
		if("addition".equals(operation)) {
			result = num1+ num2;
		}
		if("subtraction".equals(operation)) {
			result = num1-num2;
		}
		if("multiplication".equals(operation)) {
			result= num1*num2;
		}
		if("division".equals(operation)) {
			result = num1/num2;
		}
		out.println("<!DOCTYPE html>\n"
				+ "<html>\n"
				+ "<head>\n"
				+ "<meta charset=\"UTF-8\">\n"
				+ "<title>Halo</title>\n"
				+ "<link rel=\"stylesheet\" href=\"st.css\">\n"
				+ "</head>\n"
				+ "<body>\n"
				+ "<div id=\"moo\">\n"
				+ "<form   action=\"Operations\" method=\"get\">\n"
				+ "   <div class=\"op\"><div id=\"op1\"><input type=\"radio\" name=\"operation\" value=\"addition\"> Addition</div>\n"
				+ "   <div id=\"op2\"> <input type=\"radio\" name=\"operation\" value=\"subtraction\"> Subtraction</div>\n"
				+ "   <div id=\"op3\"><input type=\"radio\" name=\"operation\" value=\"multiplication\"> Multiplication</div> \n"
				+ "    <div id=\"op4\">  <input type=\"radio\" name=\"operation\" value=\"division\"> Division </div></div> \n"
				+ "      <input type=\"number\" name=\"num1\" placeholder=\"enter no.1\"  value=\"0\"class=\"write\">\n"
				+ "      <input type=\"number\" name=\"num2\" placeholder=\"enter no.2\" value=\"0\" class=\"write\">\n"
				+ "    <input type=\"submit\" class=\"button\">\n"
				+ "      <input type=\"number\" name=\"result\" placeholder=\"result\" value="+ result+" class=\"write\">\n"
				+ "</form>\n"
				+ "</div>\n"
				+ " 	\n"
				+ "</body></html>\n");
	}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
