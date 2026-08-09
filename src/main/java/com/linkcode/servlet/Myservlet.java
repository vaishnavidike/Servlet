package com.linkcode.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class Myservlet extends HttpServlet {
	
	
//	@Override
//	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//		this.doPost(req, resp);
//	}
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		resp.setContentType("text/html");
		String username="admin";
		String password="admin@123";
		
		String user = req.getParameter("user");
		String pass=req.getParameter("pass");
		
		if(user.equals(username)&&pass.equals(password)) {
			resp.sendRedirect("Home.html");
			
		}else {
			resp.sendRedirect("Login.html");
			
		}
		PrintWriter writer=resp.getWriter();
		System.out.println(user+" = "+pass);
		writer.write("<h1> Username: "+user+ "</h1>");
		
	}

}
