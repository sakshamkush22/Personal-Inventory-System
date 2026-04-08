package com.dao;

import java.sql.Date;
import java.util.ArrayList;

import com.bean.BankBook;
import com.bean.Incomes;

public interface BankBookInterface {
	public int addIncome(BankBook bankbook);
	public int updateIncome(BankBook bankbook);
	public int deleteIncomee(int incId);
	public Incomes viewIncomesById(int incId);
	public ArrayList<BankBook> viewIncomesByUserId(int userId);
	public ArrayList<BankBook> viewIncomesByUserIdFromDate(int userId, Date from); 
	public ArrayList<BankBook> viewIncomesByUserIdToDate(int userId, Date to);
	public ArrayList<BankBook> viewIncomesByUserIdBetweenDates(int userId,Date from, Date to);

}
