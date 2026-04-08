package com.dao;

import java.util.ArrayList;

import com.bean.IncomeCategory;

public interface IncomeCategoryInterface {
	public int add(IncomeCategory inc);
	public int update(IncomeCategory inc);
	public int delete(int inccatidId);
	public ArrayList<IncomeCategory> getCatDetailsByUserId(int userID);
	public IncomeCategory getCatDetailsByCatidId(int incCatidId);

}
