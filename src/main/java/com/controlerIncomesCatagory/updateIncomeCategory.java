package com.controlerIncomesCatagory;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.bean.IncomeCategory;
import com.dao.IncomeCategoryImplementation;

@WebServlet("/updateIncomeCategory")
public class updateIncomeCategory extends HttpServlet {
	

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		IncomeCategory incomeCategory = new IncomeCategory();

		incomeCategory.setIncCatName(request.getParameter("cname"));
		incomeCategory.setIncCatDetails(request.getParameter("cdetails"));
		incomeCategory.setIncCatid(Integer.parseInt(request.getParameter("catID")));
		
		String register="sucessfull";

		IncomeCategoryImplementation incCatIm = new IncomeCategoryImplementation();
		int result = incCatIm.update(incomeCategory);
		
		if(result>0)
		{
			response.sendRedirect("view-all-incomes-category.jsp?messgage='Category updated successfully!'");
		}
		else
		{
			response.sendRedirect("update-incomes-category.jsp");
		}

	}

}
