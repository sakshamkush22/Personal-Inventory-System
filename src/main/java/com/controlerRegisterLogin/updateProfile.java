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

@WebServlet("/updateProfile")
public class updateProfile extends HttpServlet {


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		HttpSession session = request.getSession();
		Users bean = (Users)session.getAttribute("usr");
		
		Users users = new Users();
		users.setUserId(bean.getUserId());
		users.setName(request.getParameter("name"));
		users.setAddress(request.getParameter("addresss"));
		users.setMobile(request.getParameter("mobile"));
		users.setEmail(request.getParameter("email"));	
		String register="profile updated successfully";

		UserImplementation userIm = new UserImplementation();
		int result = userIm.updateProfileByID(users);


		if(result>0)
		{
			response.sendRedirect("users-profile.jsp?messgage="+register);
			bean.setName(request.getParameter("name"));
			bean.setMobile(request.getParameter("mobile"));
			bean.setAddress(request.getParameter("addresss"));
			bean.setEmail(request.getParameter("email"));
			
			
		}
		else
		{
			response.sendRedirect("users-profile.jsp?messgage='some error accure'");
		}
	
	}

}
