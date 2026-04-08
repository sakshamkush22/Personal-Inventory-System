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

@WebServlet("/AddExpenseCategory")
public class AddExpenseCategory extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		ExpenseCategory expenseCategory = new ExpenseCategory();

		expenseCategory.setExpCatName(request.getParameter("cname"));
		expenseCategory.setExpCatDetails(request.getParameter("cdetails"));
		expenseCategory.setUserId(Integer.parseInt(request.getParameter("userID")));
		
		String register="sucessfull";

		ExpenseCategoryImplementation expCatIm = new ExpenseCategoryImplementation();
		int result = expCatIm.add(expenseCategory);
		
		if(result>0)
		{
			response.sendRedirect("view-all-expense-category.jsp?messgage='Expense Category added successfully!'");
		}
		else
		{
			response.sendRedirect("add-expense-category.jsp");
		}
		
	}

}
