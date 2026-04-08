package com.controlerExpense;

import java.io.IOException;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.bean.BankBook;
import com.bean.CashBook;
import com.bean.Expense;
import com.bean.Incomes;
import com.dao.BankBookImplementation;
import com.dao.CashBookImplementation;
import com.dao.ExpenseImplementation;
import com.dao.IncomeImplementation;

@WebServlet("/AddExpenseServ")
public class AddExpenseServ extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Expense expense = new Expense();
		ExpenseImplementation expIm = new ExpenseImplementation();

		expense.setCatid(Integer.parseInt(request.getParameter("inc-cat-Id")));
		expense.setExpAc(request.getParameter("incName"));
		expense.setPayBy(request.getParameter("mode"));
		expense.setAmmount(Double.parseDouble(request.getParameter("ammount")));
		expense.setTransectionDate(Date.valueOf(request.getParameter("date")));
		expense.setDetails(request.getParameter("details"));
		expense.setUserId(Integer.parseInt(request.getParameter("userID")));



		if(expense.getPayBy().equals("BANK"))
		{
			BankBook bankBook = new BankBook();
			BankBookImplementation bnkIm = new BankBookImplementation();

			bankBook.setAccount(expense.getExpAc());
			bankBook.setTransectionDate(expense.getTransectionDate());
			bankBook.setAmmount(expense.getAmmount());
			bankBook.setUserId(expense.getUserId());
			bankBook.setTransectionDateType("DEBIT");

			int l = bnkIm.addIncome(bankBook);
			int result = expIm.addExpense(expense);		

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
		else if(expense.getPayBy().equals("CASH"))
		{
			CashBook cashBook = new CashBook();
			CashBookImplementation cbIm = new CashBookImplementation();

			cashBook.setAccount(expense.getExpAc());
			cashBook.setTransectionDate(expense.getTransectionDate());
			cashBook.setAmmount(expense.getAmmount());
			cashBook.setUserId(expense.getUserId());
			cashBook.setTransectionDateType("DEBIT");

			int l = cbIm.addIncome(cashBook);
			int result = expIm.addExpense(expense);	

			String register="sucessfull";

			if(result>0)
			{
				response.sendRedirect("home.jsp?messgage='Expense added successfully!'");
			}
			else
			{
				response.sendRedirect("addExpense.jsp?messgage='some error accure!!'");
			}
		}


	}

}
