package com.dao;

import java.util.ArrayList;

import com.bean.ExpenseCategory;
import com.bean.IncomeCategory;

public interface ExpenseCategoryInterface 
{
	public int add(ExpenseCategory exp);
	public int update(ExpenseCategory exp);
	public int delete(int inccatidId);
	public ArrayList<ExpenseCategory> getCatDetailsByUserId(int userID);
	public ExpenseCategory getCatDetailsByCatidId(int incCatidId);

}
