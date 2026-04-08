package com.dao;

import java.sql.Date;
import java.util.ArrayList;

import com.bean.Expense;

public interface ExpenseInterface {
	public int addExpense(Expense expense);
	public int updateExpense(Expense expense);
	public int deleteExpense(int incId);
	public Expense viewExpenseById(int incId);
	public ArrayList<Expense> viewExpenseByUserId(int userId);
	public ArrayList<Expense> viewExpenseByUserIdFromDate(int userId, Date from); 
	public ArrayList<Expense> viewExpenseByUserIdToDate(int userId, Date to);
	public ArrayList<Expense> viewExpenseByUserIdBetweenDates(int userId,Date from, Date to);


}
