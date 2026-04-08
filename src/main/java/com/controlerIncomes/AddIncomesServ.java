package com.controlerIncomes;

import java.io.IOException;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.bean.BankBook;
import com.bean.CashBook;
import com.bean.IncomeCategory;
import com.bean.Incomes;
import com.dao.BankBookImplementation;
import com.dao.CashBookImplementation;
import com.dao.IncomeCategoryImplementation;
import com.dao.IncomeImplementation;

@WebServlet("/AddIncomesServ")
public class AddIncomesServ extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Incomes incomes = new Incomes();
		IncomeImplementation incIm = new IncomeImplementation();

		incomes.setIncCatid(Integer.parseInt(request.getParameter("inc-cat-Id")));
		incomes.setIncAc(request.getParameter("incName"));
		incomes.setRecievBy(request.getParameter("mode"));
		incomes.setAmmount(Double.parseDouble(request.getParameter("ammount")));
		incomes.setTransectionDate(Date.valueOf(request.getParameter("date")));
		incomes.setRemark(request.getParameter("details"));
		incomes.setUserID(Integer.parseInt(request.getParameter("userID")));
		
		
		
		if(incomes.getRecievBy().equals("BANK"))
		{
			BankBook bankBook = new BankBook();
			BankBookImplementation bnkIm = new BankBookImplementation();
			
			bankBook.setAccount(incomes.getIncAc());
			bankBook.setTransectionDate(incomes.getTransectionDate());
			bankBook.setAmmount(incomes.getAmmount());
			bankBook.setUserId(incomes.getUserID());
			bankBook.setTransectionDateType("CREADIT");
			
			int l = bnkIm.addIncome(bankBook);
			int result = incIm.addIncomes(incomes);		
			
			String register="sucessfull";
			
			if(result>0)
			{
				response.sendRedirect("home.jsp?messgage='Incomes added successfully!'");
			}
			else
			{
				response.sendRedirect("addIncomes.jsp?messgage='some error accure!!'");
			}
			
		}
		else if(incomes.getRecievBy().equals("CASH"))
		{
			CashBook cashBook = new CashBook();
			CashBookImplementation cbIm = new CashBookImplementation();
			
			cashBook.setAccount(incomes.getIncAc());
			cashBook.setTransectionDate(incomes.getTransectionDate());
			cashBook.setAmmount(incomes.getAmmount());
			cashBook.setUserId(incomes.getUserID());
			cashBook.setTransectionDateType("CREADIT");
			
			int l = cbIm.addIncome(cashBook);
			int result = incIm.addIncomes(incomes);	
			
            String register="sucessfull";
			
			if(result>0)
			{
				response.sendRedirect("home.jsp?messgage='Incomes added successfully!'");
			}
			else
			{
				response.sendRedirect("addIncomes.jsp?messgage='some error accure!!'");
			}
		}

		
	}

}
