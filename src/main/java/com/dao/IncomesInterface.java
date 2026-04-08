package com.dao;

import java.sql.Date;
import java.util.ArrayList;

import com.bean.Incomes;

public interface IncomesInterface 
{
	public int addIncomes(Incomes incomes);
	public int updateIncomes(Incomes incomes);
	public int deleteIncomees(int incId);
	public Incomes viewIncomesById(int incId);
	public ArrayList<Incomes> viewIncomesByUserId(int userId);
	public ArrayList<Incomes> viewIncomesByUserIdFromDate(int userId, Date from); 
	public ArrayList<Incomes> viewIncomesByUserIdToDate(int userId, Date to);
	public ArrayList<Incomes> viewIncomesByUserIdBetweenDates(int userId,Date from, Date to);

}
