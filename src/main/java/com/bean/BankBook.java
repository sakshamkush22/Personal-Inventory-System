package com.bean;

import java.sql.Date;

public class BankBook 
{
	int bbId;
	String account;
	Date transectionDate;
	double ammount;
	int userId;
	String transectionDateType;
	public BankBook() {
		super();
		// TODO Auto-generated constructor stub
	}
	public BankBook(int bbId, String account, Date transectionDate, double ammount, int userId,
			String transectionDateType) {
		super();
		this.bbId = bbId;
		this.account = account;
		this.transectionDate = transectionDate;
		this.ammount = ammount;
		this.userId = userId;
		this.transectionDateType = transectionDateType;
	}
	public int getBbId() {
		return bbId;
	}
	public void setBbId(int bbId) {
		this.bbId = bbId;
	}
	public String getAccount() {
		return account;
	}
	public void setAccount(String account) {
		this.account = account;
	}
	public Date getTransectionDate() {
		return transectionDate;
	}
	public void setTransectionDate(Date transectionDate) {
		this.transectionDate = transectionDate;
	}
	public double getAmmount() {
		return ammount;
	}
	public void setAmmount(double ammount) {
		this.ammount = ammount;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getTransectionDateType() {
		return transectionDateType;
	}
	public void setTransectionDateType(String transectionDateType) {
		this.transectionDateType = transectionDateType;
	}
	@Override
	public String toString() {
		return "BankBook [bbId=" + bbId + ", account=" + account + ", transectionDate=" + transectionDate + ", ammount="
				+ ammount + ", userId=" + userId + ", transectionDateType=" + transectionDateType + "]";
	}
	
}
