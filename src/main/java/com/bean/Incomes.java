package com.bean;

import java.sql.Date;

public class Incomes 
{
	int incId;
	String incAc;
	int userID;
	int incCatid;
	double ammount;
	Date transectionDate;
	String recievBy;
	String remark;
	public Incomes() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Incomes(int incId, String incAc, int userID, int incCatid, double ammount, Date transectionDate,
			String recievBy, String remark) {
		super();
		this.incId = incId;
		this.incAc = incAc;
		this.userID = userID;
		this.incCatid = incCatid;
		this.ammount = ammount;
		this.transectionDate = transectionDate;
		this.recievBy = recievBy;
		this.remark = remark;
	}
	public int getIncId() {
		return incId;
	}
	public void setIncId(int incId) {
		this.incId = incId;
	}
	public String getIncAc() {
		return incAc;
	}
	public void setIncAc(String incAc) {
		this.incAc = incAc;
	}
	public int getUserID() {
		return userID;
	}
	public void setUserID(int userID) {
		this.userID = userID;
	}
	public int getIncCatid() {
		return incCatid;
	}
	public void setIncCatid(int incCatid) {
		this.incCatid = incCatid;
	}
	public double getAmmount() {
		return ammount;
	}
	public void setAmmount(double ammount) {
		this.ammount = ammount;
	}
	public Date getTransectionDate() {
		return transectionDate;
	}
	public void setTransectionDate(Date transectionDate) {
		this.transectionDate = transectionDate;
	}
	public String getRecievBy() {
		return recievBy;
	}
	public void setRecievBy(String recievBy) {
		this.recievBy = recievBy;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	@Override
	public String toString() {
		return "Incomes [incId=" + incId + ", incAc=" + incAc + ", userID=" + userID + ", incCatid=" + incCatid
				+ ", ammount=" + ammount + ", transectionDate=" + transectionDate + ", recievBy=" + recievBy
				+ ", remark=" + remark + "]";
	}
	
	

}
