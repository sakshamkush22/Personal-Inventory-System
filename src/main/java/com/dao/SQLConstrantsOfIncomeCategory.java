package com.dao;

public class SQLConstrantsOfIncomeCategory 
{
	public final static String ADD="insert into INCOME_CATEGORY(INC_CATNAME,INC_CATDETAILS,USER_ID) values (?,?,?)";
	public final static String UPDATE="update INCOME_CATEGORY set INC_CATNAME=?,INC_CATDETAILS=? where INC_CATID=?";
	public final static String DELETE="delete from INCOME_CATEGORY where INC_CATID=?";
	public final static String GET_CATEGORYDETAILS_BY_USER_ID="select * from INCOME_CATEGORY where USER_ID=?";
	public final static String GET_CATEGORYDETAILS_BY_CATID_ID="select * from INCOME_CATEGORY where INC_CATID=?";

}




