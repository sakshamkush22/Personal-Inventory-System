package com.dao;

import com.bean.Users;

public interface UsersInterface 
{
	public int registration(Users users);
	public Users login(Users users);
	public Users viewProfileById(int userId);
	public int updateProfileByID(Users users);
	public int changePassword(String password,String newPassword);

}
