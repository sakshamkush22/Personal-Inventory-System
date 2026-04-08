package com.controlerIncomesCatagory;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.bean.IncomeCategory;
import com.bean.Users;
import com.dao.IncomeCategoryImplementation;
import com.dao.UserImplementation;


@WebServlet("/AddIncomeCategory")
public class AddIncomeCategory extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		IncomeCategory incomeCategory = new IncomeCategory();

		incomeCategory.setIncCatName(request.getParameter("cname"));
		incomeCategory.setIncCatDetails(request.getParameter("cdetails"));
		incomeCategory.setUserId(Integer.parseInt(request.getParameter("userID")));
		
		String register="sucessfull";

		IncomeCategoryImplementation incCatIm = new IncomeCategoryImplementation();
		int result = incCatIm.add(incomeCategory);
		
		if(result>0)
		{
			response.sendRedirect("view-all-incomes-category.jsp?messgage='Category added successfully!'");
		}
		else
		{
			response.sendRedirect("add-incomes-category.jsp");
		}

	}

}
