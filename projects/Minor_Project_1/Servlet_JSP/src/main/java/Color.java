
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Color
 */
@WebServlet("/Color")
public class Color extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");

		String color = request.getParameter("color");
		if (color == null || "color".isEmpty() || "color".isBlank()) {

			color = "black";
		}

		// html code
		out.println("<!DOCTYPE html>\n" + "<html>\n" + "<head>\n" + "<meta charset=\"UTF-8\">\n"
				+ "<title>Halo</title>\n" + "<style>\n" + "	body{\n" + "	 width:100%;\n" + "	 height:100%;\n"
				+ "	 background-color:" + color + ";\n" + "	}\n" + "</style>\n" + "</head>\n" + "<body>\n"
				+ "<form action=\"Color\" method=\"get\">\n"
				+ "<input type=\"hidden\" id=\"go\" name=\"color\" value=\"black\" >\n"
				+ "<input type=\"submit\" value=\"change\">\n" + "</form>\n" + " 	\n" + "</body>\n" + "</html>");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
