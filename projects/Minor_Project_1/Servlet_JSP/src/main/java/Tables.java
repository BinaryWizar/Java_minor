

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Tables")
public class Tables extends HttpServlet{
	
	private static final long serialVersionUID = 1L;
	protected void doGet(HttpServletRequest request , HttpServletResponse response)throws ServletException,IOException{
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		//set Number
		String number = request.getParameter("num");
		int num = (number!=null)? Integer.parseInt(number):2;
		//set direction
		String direction = request.getParameter("direction");
		if(direction==null) direction="forward";
		//next direction code
		String nextDirection = direction.equals("forward")?"reverse": "forward";
		//code of html
		out.println("<html><head><title>Table Servlet</title></head><body>");
		out.println("<h2> Table of "+ num +"</h2>");
		out.println("<table border='1' cell padding='10'>");
		out.println("<tr><th>Multiplier</th><th>Result</th></tr>");
		//direction choice with nums
		if(direction.equals("reverse")){
			for(int i=10 ; i>0; i--) {
				out.println("<tr><td>"+i+"</td><td>"+ (num*i) +"</td></tr>");
			}
		}
		else {
			for(int i=1 ; i<11; i++) {
				out.println("<tr><td>"+i+"</td><td>"+ (num*i) +"</td></tr>");
			}
		}
		out.println("</table> <br>");
		//Buttons to switch directions
		out.println("<form action='Tables'method='get'>");
		out.println("<input type='hidden' name='num' value='"+ num +"'>");
		out.println("<input type='hidden' name='direction' value='"+ nextDirection +"'>");
		out.println("<button type='submit'>Switch to "+ (nextDirection.equals("forward")?"Forward":"Reverse")+"</button>");
		out.println("</form>");
		out.println("</body> </html>");
		}
	protected void doPost(HttpServletRequest request, HttpServletResponse response)throws ServletException , IOException{
		doGet(request,response);
	}
}
