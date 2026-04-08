package com.bean;

public class Users 
{
 int userId;
 String userName;
 String password;
 String name;
 String address;
 String mobile;
 String email;
public Users() {
	super();
	// TODO Auto-generated constructor stub
}
public Users(int userId, String userName, String password, String name, String address, String mobile, String email) {
	super();
	this.userId = userId;
	this.userName = userName;
	this.password = password;
	this.name = name;
	this.address = address;
	this.mobile = mobile;
	this.email = email;
}
public int getUserId() {
	return userId;
}
public void setUserId(int userId) {
	this.userId = userId;
}
public String getUserName() {
	return userName;
}
public void setUserName(String userName) {
	this.userName = userName;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getAddress() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
public String getMobile() {
	return mobile;
}
public void setMobile(String mobile) {
	this.mobile = mobile;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
@Override
public String toString() {
	return "Users [userId=" + userId + ", userName=" + userName + ", password=" + password + ", name=" + name
			+ ", address=" + address + ", mobile=" + mobile + ", email=" + email + "]";
}
 
}
