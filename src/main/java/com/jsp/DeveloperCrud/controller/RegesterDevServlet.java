package com.jsp.DeveloperCrud.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.jsp.DeveloperCrud.dao.DeveloperDAO;
import com.jsp.DeveloperCrud.entity.Developer;

@WebServlet(value = "/registerDev")
public class RegesterDevServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String name = req.getParameter("name");
		String email = req.getParameter("email") ;
		String pass = req.getParameter("password") ;
		String position = req.getParameter("position");
		int  yoe = Integer.parseInt(req.getParameter("yoe")) ;
		
		Developer d1 = new Developer(name, email, pass , position, yoe) ;
		
		DeveloperDAO.save(d1);
		
//		resp.getWriter().print("data insert successfully");
		
//		req.getRequestDispatcher("homeDeveloper.jsp").forward(req, resp);
		
		resp.sendRedirect("login.jsp");
		
		
	
	}

}
