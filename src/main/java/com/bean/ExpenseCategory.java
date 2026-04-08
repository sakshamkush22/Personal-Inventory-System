package com.bean;

public class ExpenseCategory 
{
	int expCatid;
	String expCatName;
	String expCatDetails;
	int userId;
	public ExpenseCategory() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ExpenseCategory(int expCatid, String expCatName, String expCatDetails, int userId) {
		super();
		this.expCatid = expCatid;
		this.expCatName = expCatName;
		this.expCatDetails = expCatDetails;
		this.userId = userId;
	}
	public int getExpCatid() {
		return expCatid;
	}
	public void setExpCatid(int expCatid) {
		this.expCatid = expCatid;
	}
	public String getExpCatName() {
		return expCatName;
	}
	public void setExpCatName(String expCatName) {
		this.expCatName = expCatName;
	}
	public String getExpCatDetails() {
		return expCatDetails;
	}
	public void setExpCatDetails(String expCatDetails) {
		this.expCatDetails = expCatDetails;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	@Override
	public String toString() {
		return "ExpenseCategory [expCatid=" + expCatid + ", expCatName=" + expCatName + ", expCatDetails="
				+ expCatDetails + ", userId=" + userId + "]";
	}
		
	

}
