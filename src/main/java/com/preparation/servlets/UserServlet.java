package com.preparation.servlets;


import java.io.IOException;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
public class UserServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req , HttpServletResponse resp) throws IOException {
		resp.setContentType("text/plain");
		resp.getWriter().write("Get Working");
	}
}
