package com.wipro.controller;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class Mypro
 */
@WebServlet("/Mypro")
public class Mypro extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public Mypro() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		PrintWriter out=response.getWriter();
		response.setContentType("text/html");
		
		out.println("<h1>Welcome all</h1>");
		out.println("<p>This is a <b>browser</b>....here u can search whatever u want.....u can get anything here....</p>");
		out.println("<table> <tr><th>EID</th>\r\n
				        <th>Ename</th>\r\n"
				    <th>Salary</th></tr>\r\n"
		    <tr><td>101</td> <td>King</td> <td>45000</td></tr>\r\n"
				    <tr><td>102</td><td>Smith</td><td>30000</td></tr>\r\n"
				    <tr><td>103</td> <td>Ford</td> <td>20000</td></tr>\r\n"
				+ "    </table>");
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
