package com.jsp.DeveloperCrud.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.jsp.DeveloperCrud.dao.DeveloperDAO;
import com.jsp.DeveloperCrud.entity.Developer;

@WebServlet(value = "/deleteDev")
public class DeleteDevServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		int id = Integer.parseInt(req.getParameter("id"));
		
		DeveloperDAO.delete(id);
		resp.sendRedirect("viewData");
	}

}
