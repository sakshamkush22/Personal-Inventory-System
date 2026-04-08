package com.dao;

public class SQLConstrantsExpense {
	
	public final static String ADD_EXPENSE="insert into EXPENSE(EXP_AC,	USER_ID,CATID,AMOUNT,TRANSECTION_DATE,PAY_BY,details) values(?,?,?,?,?,?,?)";
	public final static String UPDATE_EXPENSE="update EXPENSE set EXP_AC=?, USER_ID=?,CATID=?,AMOUNT=?,TRANSECTION_DATE=?,PAY_BY=?,details=? where EXP_ID=?";
	public final static String DELETE_EXPENSE="delete from EXPENSE where EXP_ID=?";
	public final static String VIEW_EXPENSE_BY_ID="select EXP_ID, EXP_AC,USER_ID,CATID,AMOUNT,TRANSECTION_DATE,PAY_BY,details from EXPENSE where  EXP_ID=?";
	public final static String VIEW_EXPENSE_BY_USER_ID="select EXP_ID, EXP_AC,USER_ID,CATID,AMOUNT,TRANSECTION_DATE,PAY_BY,details from EXPENSE where  USER_ID=?";
	public final static String VIEW_EXPENSE_BY_USER_ID_FROM_DATE="select EXP_ID, EXP_AC,USER_ID,CATID,AMOUNT,TRANSECTION_DATE,PAY_BY,details from EXPENSE where  USER_ID=? and TRANSECTION_DATE>=?";
	public final static String VIEW_EXPENSE_BY_USER_ID_TO_DATE="select EXP_ID, EXP_AC,USER_ID,CATID,AMOUNT,TRANSECTION_DATE,PAY_BY,details from EXPENSE where  USER_ID=? and TRANSECTION_DATE<=?";
	public final static String VIEW_EXPENSE_BY_USER_ID_BETEWEEN_DATE="select EXP_ID, EXP_AC,USER_ID,CATID,AMOUNT,TRANSECTION_DATE,PAY_BY,details from EXPENSE where  USER_ID=? and TRANSECTION_DATE between(?,?)";


}
