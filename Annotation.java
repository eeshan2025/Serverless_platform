package com.eshu;
import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/add")
public class Annotation extends HttpServlet
{
       /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	   public void service(HttpServletRequest req,HttpServletResponse res) throws IOException
       {
    	   int i=Integer.parseInt(req.getParameter("name1"));
    	   
    	
    	PrintWriter out=res.getWriter();
    	out.println(i);
       }
}
