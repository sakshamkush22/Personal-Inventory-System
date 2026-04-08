package com.bean;

public class IncomeCategory {
	int incCatid;
	String incCatName;
	String incCatDetails;
	int userId;
	public IncomeCategory(int incCatid, String incCatName, String incCatDetails, int userId) {
		super();
		this.incCatid = incCatid;
		this.incCatName = incCatName;
		this.incCatDetails = incCatDetails;
		this.userId = userId;
	}
	public IncomeCategory() {
		super();
		// TODO Auto-generated constructor stub
	}
	public int getIncCatid() {
		return incCatid;
	}
	public void setIncCatid(int incCatid) {
		this.incCatid = incCatid;
	}
	public String getIncCatName() {
		return incCatName;
	}
	public void setIncCatName(String incCatName) {
		this.incCatName = incCatName;
	}
	public String getIncCatDetails() {
		return incCatDetails;
	}
	public void setIncCatDetails(String incCatDetails) {
		this.incCatDetails = incCatDetails;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	@Override
	public String toString() {
		return "IncomeCategory [incCatid=" + incCatid + ", incCatName=" + incCatName + ", incCatDetails="
				+ incCatDetails + ", userId=" + userId + "]";
	}

}
