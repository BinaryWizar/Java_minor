

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/GPtest")


public class GPtest extends HttpServlet {
	
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter pw = response.getWriter();
		//response.setContentType("text/html");
		int x = Integer.parseInt(request.getParameter("no1"));
		int y = Integer.parseInt(request.getParameter("no2"));
		pw.println("sum is"+ (x+y));
		//doGet(request, response);
		}
	
	

}
