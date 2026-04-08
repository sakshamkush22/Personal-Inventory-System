package com.dao;

public class SQLConstrantsOfUeser 
{
	public final static String USER_REGISTRATION="insert into users(USER_NAME,PASSWORD,NAME,ADDRESS,MOBILE,EMAIL) values(?,?,?,?,?,?)";
	public final static String USER_LOGIN="select * from users where user_name=? and password=?";
	public final static String VIEW_PROFILE_BY_ID="select * from users where user_id=?";
	public final static String UPDATE_PROFILE_BY_ID="update users set name=?,address=?, MOBILE=?,email=? where user_id=?";
	public final static String GET_OLD_PASSOWRD="select * from users where password=?";
	public final static String CHANGE_PASSWORD="update users set password=? where password=?";
}
