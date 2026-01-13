

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/StudentTable")
public class StudentTable extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		String url = "jdbc:mysql://localhost:3306/books";
		//button
		String button = null;
		if(!"button".isEmpty()) {
			button= request.getParameter("button");
		}
		
		String query = "INSERT INTO Student(name, roll, age ) VALUES (?,?,?)";
		String query1= "Select * from Student";
		String query2 ="DELETE FROM student WHERE roll = ?";
				
		
		//now getting all the values name , age and roll;
		String name=null;
		if(!"name".isEmpty()) {
		 name = request.getParameter("name") ;}
		String textage=null;
		if(!"age".isEmpty()) {
			textage =request.getParameter("age");}
		Integer age= null;
		//validating before parsing
		if(textage!=null&& !textage.isEmpty()) {
			age= Integer.parseInt(textage);
		}
		String roll=null;
		if(!"roll".isEmpty()) {
		 roll = request.getParameter("roll");}
		
		boolean emptyinputs= name==null|| name.isBlank() || textage==null|| textage.isBlank()|| roll==null|| roll.isBlank();
		if(button!=null && emptyinputs) {
			response.sendRedirect("StudentTable");
		}
		try {
			//connecting with jdbc
			Connection con = DriverManager.getConnection(url,"root","admin@2024");
			//operation starts
			if("Add".equals(button) ) {
				PreparedStatement ps = con.prepareStatement(query);
				ps.setString(1,name);
				ps.setString(2,roll);
				ps.setInt(3,age);
				ps.executeUpdate();
				//closing ps
				ps.close();
			}
			else if("remove".equals(button)) {
				PreparedStatement ps= con.prepareStatement(query2);
				ps.setString(1, roll);
				ps.executeUpdate();
				//closing ps
				ps.close();
	
			}
			PreparedStatement views = con.prepareStatement(query1);
			ResultSet rs = views.executeQuery();
			
			//html
			out.println("<!DOCTYPE html>\n"
					+ "<html>\n"
					+ "<head>\n"
					+ "<meta charset=\"UTF-8\">\n"
					+ "<title>Insert title here</title>\n"
					+ "</head>\n"
					+ "<body>\n"
					+ "<h4>WELCOME TO CLASS</h4>\n"
					+ "<form action=\"StudentTable\" method=\"get\">\n"
					+ "<p> Name: </p><input type=\"text\" name=\"name\"  placeholder=\"name\" >\n"
					+ "<p> Roll: </p><input type=\"text\" name=\"roll\" placeholder=\"roll\" >\n"
					+ "<p> Age: </p><input type=\"number\" name=\"age\" placeholder=\"age\" >\n"
					+ " <br><br>\n"
					+ "<input type=\"submit\" name=\"button\" value=\"Add\">\n"
					+ "<input type=\"submit\" name=\"button\" value=\"remove\">\n"
					+ "</form>\n <br> <br>");
					
					out.println("<table border='1'>");
					out.println("<tr><th>Roll</th><th>Name</th><th>Age</th></tr>");

					while (rs.next()) {
					    out.println("<tr>");
					    out.println("<td>" + rs.getString("roll") + "</td>");
					    out.println("<td>" + rs.getString("name") + "</td>");
					    out.println("<td>" + rs.getInt("age") + "</td>");
					    out.println("</tr>");
					}

					out.println("</table></body></html>");

					//closing all the resource
					rs.close();
					views.close();
					con.close();
			
		}
		catch(Exception e)
		{  e.printStackTrace();
			}
		}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
