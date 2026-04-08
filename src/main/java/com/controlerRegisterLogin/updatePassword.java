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

@WebServlet("/updatePassword")
public class updatePassword extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
       HttpSession session = request.getSession();
       
       Users bean =(Users)session.getAttribute("usr");

		String password=request.getParameter("password");
		String newPassword=request.getParameter("newpassword");
		String renewpassword=request.getParameter("renewpassword");
		String register="password change succe";
		
		UserImplementation userIm = new UserImplementation();
	
		
		if(newPassword.equals(renewpassword))
		{
			if(password.equals(bean.getPassword()))
			{
				int changePassword = userIm.changePassword(password, renewpassword);
			    if(changePassword>0)
			    {
			    	response.sendRedirect("users-profile.jsp?messgage="+register);
			    }
			    else
			    {
			    	response.sendRedirect("users-profile.jsp?messgage='some error accure '");
			    	
			    }
		
				
			}
			else
			{
				response.sendRedirect("users-profile.jsp?messgage='old password is not correct'");
				
			}
			
		}
		else
		{
			response.sendRedirect("users-profile.jsp?messgage='new password and confrim passoword not matching'");
		}
	}

}
