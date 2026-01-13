

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Table")
public class Table extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Table() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//set  number
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		String numb = request.getParameter("num");
		int number = (numb!=null) ? Integer.parseInt(numb):5;
		
		//Get direction
		String direction = request.getParameter("direction");
		if(direction==null) direction="forward";
		
		//h code
		 out.println("<html><head><title>Table Servlet</title></head><body>");
	        out.println("<h2>Table of " + number + "</h2>");

	        out.println("<table border='1' cellpadding='10'>");
	        out.println("<tr><th>Multiplier</th><th>Result</th></tr>");
	        
	  
	      
	                if (direction.equals("reverse")) {
	                    for (int i = 10; i >= 1; i--) {
	                        out.println("<tr><td>" + i + "</td><td>" + (number * i) + "</td></tr>");
	                    }
	                } else {
	                    for (int i = 1; i <= 10; i++) {
	                        out.println("<tr><td>" + i + "</td><td>" + (number * i) + "</td></tr>");
	                    }
	                }

	                out.println("</table><br>");

	                // Buttons to switch direction
	                out.println("<form action='Table' method='get'>");
	                out.println("<input type='hidden' name='num' value='" + number + "'>");
	                out.println("<input type='submit' name='direction' value='forward'>");
	                out.println("<input type='submit' name='direction' value='reverse'>");
	                out.println("</form>");

	                out.println("</body></html>");
	            }
	        


		
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
