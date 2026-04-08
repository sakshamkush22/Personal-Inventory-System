package com.dao;

public class SQLConstrantsOfExpenseCategory 
{
	public final static String ADD="insert into EXPENSE_CATAGORY(EXP_CATNAME,EXP_CATDETAILS,USER_ID) values(?,?,?)";
	public final static String UPDATE="update EXPENSE_CATAGORY set EXP_CATNAME=?,EXP_CATDETAILS=? where EXP_CATID=?";
	public final static String DELETE="delete from EXPENSE_CATAGORY where EXP_CATID=?";
	public final static String GET_CATEGORYDETAILS_BY_USER_ID="select * from EXPENSE_CATAGORY where USER_ID=?";
	public final static String GET_CATEGORYDETAILS_BY_CATID_ID="select * from EXPENSE_CATAGORY where EXP_CATID=?";
	

}
