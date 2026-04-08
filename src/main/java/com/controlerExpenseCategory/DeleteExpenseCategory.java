package com.controlerExpenseCategory;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.dao.ExpenseCategoryImplementation;
import com.dao.IncomeCategoryImplementation;

@WebServlet("/DeleteExpenseCategory")
public class DeleteExpenseCategory extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int catId =(Integer.parseInt((request.getParameter("catId"))));

		ExpenseCategoryImplementation expIm = new ExpenseCategoryImplementation();
		int delete = expIm.delete(catId);


		if(delete>0)
		{
			response.sendRedirect("view-all-expense-category.jsp?messgage=Category deleted successfully");
		}
		else
		{
			response.sendRedirect("view-all-expense-category.jsp?messgage=some error accour");
		}

	}

}
