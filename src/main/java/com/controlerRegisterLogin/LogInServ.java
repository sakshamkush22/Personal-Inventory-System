package com.controlerRegisterLogin;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.bean.Users;
import com.dao.UserImplementation;

public class LogInServ extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		Users user = new Users();
		user.setUserName(request.getParameter("userName"));
		user.setPassword(request.getParameter("password"));
		String msg="wrong account user Name password";

		UserImplementation userIm = new UserImplementation();
		user = userIm.login(user);

		if(user==null)
		{
			response.sendRedirect("page-login.jsp?messgage="+msg);	  

		}
		else
		{
			HttpSession session = request.getSession();
			session.setAttribute("usr",user);
			response.sendRedirect("home.jsp");
		}	

	}


}
