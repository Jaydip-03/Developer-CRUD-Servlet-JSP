package com.jsp.DeveloperCrud.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.jsp.DeveloperCrud.dao.DeveloperDAO;
import com.jsp.DeveloperCrud.entity.Developer;

@WebServlet("/updateDev")
public class UpdateDevServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		int id = Integer.parseInt(req.getParameter("id")) ;
		
		Developer d = DeveloperDAO.getByid(id) ;
		
		req.setAttribute("dev", d);
		
		req.getRequestDispatcher("updateDeve.jsp").forward(req, resp);
	}
	
	
	// save update data
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
	  
		int id =
                Integer.parseInt(req.getParameter("id"));

        String name =
                req.getParameter("name");

        String email =
                req.getParameter("email");

        String password =
                req.getParameter("password");

        String position =
                req.getParameter("position");

        int yoe =
                Integer.parseInt(req.getParameter("yoe"));
        
        Developer d = new Developer(name, email, password, position, yoe) ;
        
        d.setId(id);
        
        DeveloperDAO.update(d);
        
        resp.sendRedirect("viewData");
	}

}
