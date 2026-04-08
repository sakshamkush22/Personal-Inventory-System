package com.bean;

import java.sql.Date;

public class Expense {
	int expId;
	String expAc;
	int userId;
	int catid;
	double ammount;
	Date transectionDate;
	String payBy;
	String details;
	public Expense() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Expense(int expId, String expAc, int userId, int catid, double ammount, Date transectionDate, String payBy,
			String details) {
		super();
		this.expId = expId;
		this.expAc = expAc;
		this.userId = userId;
		this.catid = catid;
		this.ammount = ammount;
		this.transectionDate = transectionDate;
		this.payBy = payBy;
		this.details = details;
	}
	public int getExpId() {
		return expId;
	}
	public void setExpId(int expId) {
		this.expId = expId;
	}
	public String getExpAc() {
		return expAc;
	}
	public void setExpAc(String expAc) {
		this.expAc = expAc;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public int getCatid() {
		return catid;
	}
	public void setCatid(int catid) {
		this.catid = catid;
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
	public String getPayBy() {
		return payBy;
	}
	public void setPayBy(String payBy) {
		this.payBy = payBy;
	}
	public String getDetails() {
		return details;
	}
	public void setDetails(String details) {
		this.details = details;
	}
	@Override
	public String toString() {
		return "Expense [expId=" + expId + ", expAc=" + expAc + ", userId=" + userId + ", catid=" + catid + ", ammount="
				+ ammount + ", transectionDate=" + transectionDate + ", payBy=" + payBy + ", details=" + details + "]";
	}
	

}
