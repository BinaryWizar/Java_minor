

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.*;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebInitParam;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet(urlPatterns={"/regBook"},
  initParams= {
		  @WebInitParam(name="cs", value="jdbc:mysql://localhost:3306/books"),
		  @WebInitParam(name= "username", value="root"),
		  @WebInitParam(name= "pass", value ="admin@2024")
  })
public class FirstJDBCServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
  
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		PrintWriter pw = response.getWriter();
		Connection con = null;
		
		ServletConfig cfg = getServletConfig();
		String connectionString = cfg.getInitParameter("cs");
		String un = cfg.getInitParameter("username");
		String pass = cfg.getInitParameter("pass");
		
		String st = "INSERT INTO bookList(id ,BookName, Author , Price ) VALUES (?, ?,?,?)";
		
		String action = request.getParameter("action");
		try {
			Class.forName("com.mysql.jdbc.Driver");
			con = DriverManager.getConnection(connectionString,un , pass);
			if("enter".equals(action)) {
			PreparedStatement ps = con.prepareStatement(st);
			
			int ID = Integer.parseInt(request.getParameter("id"));
			String bookName = request.getParameter("BookName");
			String Author = request.getParameter("Author");
			int Price = Integer.parseInt(request.getParameter("Price"));
		
			ps.setInt(1,ID);
			ps.setString(2, bookName);
			ps.setString(3, Author);
			ps.setInt(4, Price);
			
			int RowsAffected = ps.executeUpdate();
			
			pw.println("query inserted successfully!!"+ RowsAffected+" Rows Affected");}
			else if("check".equals(action)) {
				String bookName = request.getParameter("BookName");
				
				String sn = "Select * from bookList where BookName=?";
				PreparedStatement ps = con.prepareStatement(sn);
				ps.setString(1, bookName);
				ResultSet rs = ps.executeQuery();
				if(rs.next()) {
					pw.println(bookName+"price is "+ rs.getInt("Price"));
				}
				else {
					response.sendRedirect("https://www.google.com/search?q= price of book "+ bookName);
				}
		
				
			}
			
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		
		}

	

}
