package com.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.bean.BankBook;
import com.bean.CashBook;
import com.bean.Incomes;

public class CashBookImplementation implements CashBookInterface{
	Connection con=null;
	PreparedStatement pstmt =null;
	int executeUpdate=0;

	@Override
	public int addIncome(CashBook cashBook) {
		try
		{
			con = MyConnection.getConnection();
			pstmt= con.prepareStatement(SQLConstrantsOfCashBook.ADD_INCOMES);
			pstmt.setString(1, cashBook.getAccount());
			pstmt.setDate(2, (Date) cashBook.getTransectionDate());
			pstmt.setDouble(3, cashBook.getAmmount());
			pstmt.setInt(4, cashBook.getUserId());
			pstmt.setString(5, cashBook.getTransectionDateType());
		    executeUpdate = pstmt.executeUpdate();		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return executeUpdate;
	}

	@Override
	public int updateIncome(CashBook cashBook) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int deleteIncomee(int incId) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public Incomes viewIncomesById(int incId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ArrayList<CashBook> viewIncomesByUserId(int userId) {
		ArrayList<CashBook> al = null;
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfCashBook.VIEW_INCOMES_BY_USER_ID);
			pstmt.setInt(1, userId);
			ResultSet rs = pstmt.executeQuery();
			
			boolean flag=true;		
			while(rs.next())
			{
				if(flag==true)
				{
				 al=new ArrayList<CashBook>();
				 flag=false;
				}
				CashBook cashBook = new CashBook();
				cashBook.setCbId(rs.getInt("CBID"));
				cashBook.setAccount(rs.getString("ACCOUNT"));
				cashBook.setTransectionDate(rs.getDate("TRANSECTION_DATE"));
				cashBook.setAmmount(rs.getDouble("AMOUNT"));
				cashBook.setTransectionDateType(rs.getString("TRANSECTION_TYPE"));
				al.add(cashBook);
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

		return al;	
	}

	@Override
	public ArrayList<CashBook> viewIncomesByUserIdFromDate(int userId, Date from) {
		ArrayList<CashBook> al=null;
		CashBook cashBook=null;
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfCashBook.VIEW_INCOMES_BY_USER_ID_FROM_DATE);
			pstmt.setInt(1, userId);
			pstmt.setDate(2, from);
			ResultSet rs = pstmt.executeQuery();
			
			boolean flag=true;
			while(rs.next())
			{
				if(flag)
				{
					al=new ArrayList<CashBook>();
					flag=false;
				}
				cashBook = new CashBook();
				cashBook.setCbId(rs.getInt("CBID"));
				cashBook.setAccount(rs.getString("ACCOUNT"));
				cashBook.setTransectionDate(rs.getDate("TRANSECTION_DATE"));
				cashBook.setAmmount(rs.getDouble("AMOUNT"));
				cashBook.setTransectionDateType(rs.getString("TRANSECTION_TYPE"));
				al.add(cashBook);
			}

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
        return al;
	}

	@Override
	public ArrayList<CashBook> viewIncomesByUserIdToDate(int userId, Date to) {
		ArrayList<CashBook> al=null;
		CashBook cashBook=null;
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfCashBook.VIEW_INCOMES_BY_USER_ID_TO_DATE);
			pstmt.setInt(1, userId);
			pstmt.setDate(2, to);
			ResultSet rs = pstmt.executeQuery();
			
			boolean flag=true;
			while(rs.next())
			{
				if(flag)
				{
					al=new ArrayList<CashBook>();
					flag=false;
				}
				cashBook = new CashBook();
				cashBook.setCbId(rs.getInt("CBID"));
				cashBook.setAccount(rs.getString("ACCOUNT"));
				cashBook.setTransectionDate(rs.getDate("TRANSECTION_DATE"));
				cashBook.setAmmount(rs.getDouble("AMOUNT"));
				cashBook.setTransectionDateType(rs.getString("TRANSECTION_TYPE"));
				al.add(cashBook);
			}

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
        return al;
	}

	@Override
	public ArrayList<CashBook> viewIncomesByUserIdBetweenDates(int userId, Date from, Date to) {
		ArrayList<CashBook> al=null;
		CashBook cashBook=null;
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfCashBook.);
			pstmt.setInt(1, userId);
			pstmt.setDate(2, from);
			pstmt.setDate(3, to);
			ResultSet rs = pstmt.executeQuery();
			
			boolean flag=true;
			while(rs.next())
			{
				if(flag)
				{
					al=new ArrayList<CashBook>();
					flag=false;
				}
				cashBook = new CashBook();
				cashBook.setCbId(rs.getInt("CBID"));
				cashBook.setAccount(rs.getString("ACCOUNT"));
				cashBook.setTransectionDate(rs.getDate("TRANSECTION_DATE"));
				cashBook.setAmmount(rs.getDouble("AMOUNT"));
				cashBook.setTransectionDateType(rs.getString("TRANSECTION_TYPE"));
				al.add(cashBook);
			}

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
        return al;
	}

}
