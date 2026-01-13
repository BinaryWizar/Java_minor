

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class NumToLetter
 */
@WebServlet("/NumToLetter")
public class NumToLetter extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public NumToLetter() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
    public String NumVal(int number) {
    	switch(number) {
    	case 0:
    		return "zero";
    		
    	case 1:
    		return "one";
    		
    	case 2:
    		return "two";
    		
    	case 3:
    		return "three";	
    	
    	case 4:
    		return "four";
    	case 5:
    		return "five";
    	case 6:
    		return "six";
    	case 7:
    		return "seven";
    	case 8:
    		return "eight";
    	case 9:
    		return "nine";
    	}
		return null;
    }
    
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//prerequisites
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();
		Integer num = 0;
		String numb=null;
		if(!"num".isEmpty() || !"num".isBlank()) {
			 numb = request.getParameter("num");
		}
		if(numb!=null && !numb.isEmpty()) {
			num = Integer.parseInt(numb);
		}
		if("num".isBlank()|| "num".isEmpty()){
			response.sendRedirect("NumToLetter");
		
		}
		// getting the tens digit
		int multiplier =1;
		for(int i= num/10 ; i>0; i=i/10) {
			multiplier= multiplier*10; 
		}
		
		Integer testNum =num;
		Integer n=0;
		for(int i= multiplier; i>0; i=i/10) {
			if(i>0) {
				n = testNum/i;
				out.print(NumVal(n)+" ");
				testNum = testNum- (n*i);
				}
				
			else{break;}
		}
		out.println("<!DOCTYPE html>\n"
				+ "<html>\n"
				+ "<head>\n"
				+ "<meta charset=\"UTF-8\">\n"
				+ "<title>Insert title here</title>\n"
				+ "</head>\n"
				+ "<body>\n"
				+ "	<form action=\"NumToLetter\" method=\"get\">\n"
				+ "	<input type=\"number\" name=\"num\">\n"
				+ "		<input type=\"submit\"name=\"submit\" value=\"submit\">\n"
				+ "	</form>\n"
				+ "</body>\n"
				+ "</html>");
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
