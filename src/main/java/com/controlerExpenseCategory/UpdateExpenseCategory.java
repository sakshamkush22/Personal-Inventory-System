package com.controlerExpenseCategory;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.bean.ExpenseCategory;
import com.bean.IncomeCategory;
import com.dao.ExpenseCategoryImplementation;
import com.dao.IncomeCategoryImplementation;

@WebServlet("/UpdateExpenseCategory")
public class UpdateExpenseCategory extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ExpenseCategory incomeCategory = new ExpenseCategory();

		incomeCategory.setExpCatName(request.getParameter("cname"));
		incomeCategory.setExpCatDetails(request.getParameter("cdetails"));
		incomeCategory.setExpCatid(Integer.parseInt(request.getParameter("catID")));
		
		String register="sucessfull";

		ExpenseCategoryImplementation expCatIm = new ExpenseCategoryImplementation();
		int result = expCatIm.update(incomeCategory);
		
		if(result>0)
		{
			response.sendRedirect("view-all-expense-category.jsp?messgage='Category updated successfully!'");
		}
		else
		{
			response.sendRedirect("update-expense-category.jsp");
		}

	}

}
