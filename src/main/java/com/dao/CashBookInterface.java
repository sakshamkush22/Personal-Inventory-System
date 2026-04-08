package com.dao;

import java.sql.Date;
import java.util.ArrayList;

import com.bean.BankBook;
import com.bean.CashBook;
import com.bean.Incomes;

public interface CashBookInterface {
	public int addIncome(CashBook cashBook);
	public int updateIncome(CashBook cashBook);
	public int deleteIncomee(int incId);
	public Incomes viewIncomesById(int incId);
	public ArrayList<CashBook> viewIncomesByUserId(int userId);
	public ArrayList<CashBook> viewIncomesByUserIdFromDate(int userId, Date from); 
	public ArrayList<CashBook> viewIncomesByUserIdToDate(int userId, Date to);
	public ArrayList<CashBook> viewIncomesByUserIdBetweenDates(int userId,Date from, Date to);

}
