package com.jsp.DeveloperCrud.controller;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.jsp.DeveloperCrud.dao.DeveloperDAO;
import com.jsp.DeveloperCrud.entity.Developer;

@WebServlet(value = "/viewData")
public class DisaplyaDevServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		List<Developer> list = DeveloperDAO.getAll();
		
//		req.setAttribute("li", li);.
		req.setAttribute("list", list);
		req.getRequestDispatcher("displayDevloper.jsp").forward(req, resp);
	}

}
