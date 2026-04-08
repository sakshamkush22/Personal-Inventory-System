package com.controlerIncomesCatagory;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.IncomeCategoryImplementation;

@WebServlet("/DeleteIncomeCategory")
public class DeleteIncomeCategory extends HttpServlet {


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException 
	{
		int catId =(Integer.parseInt((request.getParameter("catId"))));
		
		IncomeCategoryImplementation inIm = new IncomeCategoryImplementation();
		int delete = inIm.delete(catId);
		
		
		if(delete>0)
		{
			response.sendRedirect("view-all-incomes-category.jsp?messgage=Category deleted successfully");
		}
		else
		{
			response.sendRedirect("view-all-incomes-category.jsp?messgage=some error accour");
		}
	
	}

}
