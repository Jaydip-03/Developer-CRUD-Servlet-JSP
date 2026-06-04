package com.jsp.DeveloperCrud.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.jsp.DeveloperCrud.dao.DeveloperDAO;
import com.jsp.DeveloperCrud.entity.Developer;

@WebServlet("/loginDev")
public class LoginServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		String email = req.getParameter("email");
        String password = req.getParameter("password");
        
        Developer d = DeveloperDAO.login(email, password) ;
        
        if (d!= null) {
			
        	HttpSession sessioin = req.getSession();
        	
        	sessioin.setAttribute("dev", d);
        	
        	resp.sendRedirect("dashboard.jsp");
		}
        else {
        	resp.sendRedirect("login.jsp");
        }
	}

}
