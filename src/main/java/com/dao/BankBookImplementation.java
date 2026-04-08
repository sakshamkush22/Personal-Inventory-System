package com.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import org.apache.tomcat.jni.OS;

import com.bean.BankBook;
import com.bean.ExpenseCategory;
import com.bean.Incomes;

public class BankBookImplementation implements BankBookInterface{
	Connection con=null;
	PreparedStatement pstmt =null;
	int executeUpdate=0;

	@Override
	public int addIncome(BankBook bankbook) {
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfBankBook.ADD_INCOMES);
			pstmt.setString(1, bankbook.getAccount());
			pstmt.setDate(2, bankbook.getTransectionDate());			
			pstmt.setDouble(3, bankbook.getAmmount());
			pstmt.setInt(4, bankbook.getUserId());
			pstmt.setString(5, bankbook.getTransectionDateType());
			executeUpdate = pstmt.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return executeUpdate;
	}

	@Override
	public int updateIncome(BankBook bankbook) {
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfBankBook.UPDATE_INCOMES);
			pstmt.setString(1, bankbook.getAccount());
			pstmt.setDate(2, bankbook.getTransectionDate());			
			pstmt.setDouble(3, bankbook.getAmmount());
			pstmt.setString(4, bankbook.getTransectionDateType());
			pstmt.setInt(5, bankbook.getBbId());
			executeUpdate = pstmt.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return executeUpdate;
	}

	@Override
	public int deleteIncomee(int incId) {
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfBankBook.DELETE_INCOMES);
			pstmt.setInt(1, incId);
			executeUpdate = pstmt.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return executeUpdate;
	}

	@Override
	public Incomes viewIncomesById(int incId) {
		return null;
	}

	@Override
	public ArrayList<BankBook> viewIncomesByUserId(int userId) {
		
		ArrayList<BankBook> al = null;
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfBankBook.VIEW_INCOMES_BY_USER_ID);
			pstmt.setInt(1, userId);
			ResultSet rs = pstmt.executeQuery();
			
			boolean flag=true;		
			while(rs.next())
			{
				if(flag==true)
				{
				 al=new ArrayList<BankBook>();
				 flag=false;
				}
				BankBook bankbook = new BankBook();
				bankbook.setBbId(rs.getInt("BBID"));
				bankbook.setAccount(rs.getString("ACCOUNT"));
				bankbook.setTransectionDate(rs.getDate("TRANSECTION_DATE"));
				bankbook.setAmmount(rs.getDouble("AMOUNT"));
				bankbook.setTransectionDateType(rs.getString("TRANSECTION_TYPE"));
				al.add(bankbook);
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

		return al;
	}

	@Override
	public ArrayList<BankBook> viewIncomesByUserIdFromDate(int userId, Date from) {
		ArrayList<BankBook> al=null;
		BankBook bankBook=null;
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfBankBook.VIEW_INCOMES_BY_USER_ID_FROM_DATE);
			pstmt.setInt(1, userId);
			pstmt.setDate(2, from);
			ResultSet rs = pstmt.executeQuery();
			
			boolean flag=true;
			while(rs.next())
			{
				if(flag)
				{
					al=new ArrayList<BankBook>();
					flag=false;
				}
				bankBook = new BankBook();
				bankBook.setBbId(rs.getInt("BBID"));
				bankBook.setAccount(rs.getString("ACCOUNT"));
				bankBook.setTransectionDate(rs.getDate("TRANSECTION_DATE"));
				bankBook.setAmmount(rs.getDouble("AMOUNT"));
				bankBook.setTransectionDateType(rs.getString("TRANSECTION_TYPE"));
				al.add(bankBook);
			}

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
        return al;
	}

	@Override
	public ArrayList<BankBook> viewIncomesByUserIdToDate(int userId, Date to) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public ArrayList<BankBook> viewIncomesByUserIdBetweenDates(int userId, Date from, Date to) {
		ArrayList<BankBook> al=null;
		BankBook bankBook=null;
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfBankBook.VIEW_INCOMES_BY_USER_ID_BETEWEEN_DATE);
			pstmt.setInt(1, userId);
			pstmt.setDate(2, from);
			pstmt.setDate(3, to);
			ResultSet rs = pstmt.executeQuery();
			
			boolean flag=true;
			while(rs.next())
			{
				if(flag)
				{
					al=new ArrayList<BankBook>();
					flag=false;
				}
				bankBook = new BankBook();
				bankBook.setBbId(rs.getInt("BBID"));
				bankBook.setAccount(rs.getString("ACCOUNT"));
				bankBook.setTransectionDate(rs.getDate("TRANSECTION_DATE"));
				bankBook.setAmmount(rs.getDouble("AMOUNT"));
				bankBook.setTransectionDateType(rs.getString("TRANSECTION_TYPE"));
				al.add(bankBook);
			}

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
        return al;
	}

}
