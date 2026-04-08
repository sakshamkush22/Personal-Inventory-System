package com.controlerRegisterLogin;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.bean.Users;
import com.dao.UserImplementation;

public class RegisterServ extends HttpServlet {


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		Users users = new Users();

		users.setUserName(request.getParameter("username"));
		users.setPassword(request.getParameter("password"));
		users.setName(request.getParameter("name"));
		users.setAddress(request.getParameter("addresss"));
		users.setMobile(request.getParameter("mobile"));
		users.setEmail(request.getParameter("email"));	
		String register="sucessfull";

		UserImplementation userIm = new UserImplementation();
		int result = userIm.registration(users);


		if(result>0)
		{
			response.sendRedirect("page-login.jsp?messgage="+register);
		}
		else
		{
			response.sendRedirect("pages-register.html?messgage='some error accure'");
		}
	}

}
