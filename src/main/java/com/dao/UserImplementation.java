package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.bean.Users;

public class UserImplementation implements UsersInterface{
	Connection con=null;
	PreparedStatement pstmt=null;
	int record;
	Users bean=null;

	@Override
	public int registration(Users users) {
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfUeser.USER_REGISTRATION);

			pstmt.setString(1, users.getUserName());
			pstmt.setString(2, users.getPassword());
			pstmt.setString(3, users.getName());
			pstmt.setString(4, users.getAddress());
			pstmt.setString(5, users.getMobile());
			pstmt.setString(6, users.getEmail());

			record= pstmt.executeUpdate();	
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return record;
	}

	@Override
	public Users login(Users users) 
	{

		try {
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfUeser.USER_LOGIN);
			pstmt.setString(1, users.getUserName());
			pstmt.setString(2, users.getPassword());
			ResultSet rs = pstmt.executeQuery();
			//USER_ID,USER_NAME,PASSWORD,NAME,ADDRESS,MOBILE,EMAIL
			if(rs.next())
			{
				bean = new Users();
				bean.setUserId(rs.getInt("USER_ID"));
				bean.setUserName(rs.getString("USER_NAME"));
				bean.setPassword(rs.getString("PASSWORD"));
				bean.setName(rs.getString("NAME"));
				bean.setAddress(rs.getString("ADDRESS"));
				bean.setMobile(rs.getString("MOBILE"));
				bean.setEmail(rs.getString("EMAIL"));
			}

		} catch (Exception e) {
			e.printStackTrace();


		}
		return bean;
	}
	//USER_ID,USER_NAME,PASSWORD,NAME,ADDRESS,MOBILE,EMAIL
	@Override
	public Users viewProfileById(int userId) 
	{
		Users users = new Users();
		try {
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfUeser.VIEW_PROFILE_BY_ID);
			pstmt.setInt(1, userId);
			ResultSet rs = pstmt.executeQuery();
			rs.next();
			users.setUserId(rs.getInt("USER_ID"));
			users.setUserName(rs.getString("user_name"));
			users.setPassword(rs.getString("password"));
			users.setName(rs.getString("name"));
			users.setAddress(rs.getString("address"));
			users.setMobile(rs.getString("mobile"));
			users.setEmail(rs.getString("email"));

			return users;

		} catch (Exception e) 
		{
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public int updateProfileByID(Users users) 
	{
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfUeser.UPDATE_PROFILE_BY_ID);

			pstmt.setString(1, users.getName());
			pstmt.setString(2, users.getAddress());
			pstmt.setString(3, users.getMobile());
			pstmt.setString(4, users.getEmail());
			pstmt.setInt(5, users.getUserId());
			record= pstmt.executeUpdate();

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return record;

	}

	@Override
	public int changePassword(String password,String newPassword) 
	{
		int result=0;
		try {
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfUeser.CHANGE_PASSWORD);
			pstmt.setString(1,newPassword);
			pstmt.setString(2, password);
			pstmt.executeUpdate();
            result=1;


		} catch (Exception e) 
		{
			e.printStackTrace();
		}

		return result;
	}

}
