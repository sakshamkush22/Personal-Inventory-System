package com.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.bean.IncomeCategory;
import com.bean.Incomes;

public class IncomeImplementation implements IncomesInterface{
	Connection con =null;
	PreparedStatement pstmt;
	int executeUpdate;
	@Override
	public int addIncomes(Incomes incomes) 
	{
		try
		{
			con = MyConnection.getConnection();
			pstmt= con.prepareStatement(SQLConstrantsOfIncome.ADD_INCOMES);
			pstmt.setString(1, incomes.getIncAc());
			pstmt.setInt(2, incomes.getUserID());
			pstmt.setInt(3, incomes.getIncCatid());	
			pstmt.setDouble(4, incomes.getAmmount());
			pstmt.setDate(5, (Date) incomes.getTransectionDate());
			pstmt.setString(6, incomes.getRecievBy());
			pstmt.setString(7, incomes.getRemark());

			executeUpdate = pstmt.executeUpdate();		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return executeUpdate;
	}
	@Override
	public int updateIncomes(Incomes incomes) 
	{
		try
		{
			con = MyConnection.getConnection();
			pstmt= con.prepareStatement(SQLConstrantsOfIncome.UPDATE_INCOMES);
			pstmt.setString(1, incomes.getIncAc());
			pstmt.setInt(2, incomes.getUserID());
			pstmt.setInt(3, incomes.getIncCatid());	
			pstmt.setDouble(4, incomes.getAmmount());
			pstmt.setDate(5, (Date) incomes.getTransectionDate());
			pstmt.setString(6, incomes.getRecievBy());
			pstmt.setString(7, incomes.getRemark());
			pstmt.setInt(8, incomes.getIncCatid());
			executeUpdate = pstmt.executeUpdate();		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return executeUpdate;
	}
	@Override
	public int deleteIncomees(int incId) {
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfIncome.DELETE_INCOMES);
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
		Incomes income=null;
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfIncome.VIEW_INCOMES_BY_ID);
			pstmt.setInt(1, incId);
			ResultSet rs = pstmt.executeQuery();

			if(rs.next())
			{
				income = new Incomes();
				income.setIncId(rs.getInt("INC_ID"));
				income.setIncAc(rs.getString("INC_AC"));
				income.setUserID(rs.getInt("USER_ID"));
				income.setAmmount(rs.getDouble("AMOUNT"));
				income.setIncCatid(rs.getInt("INC_CATID"));
				income.setRecievBy(rs.getString("RECIVE_BY"));
				income.setRemark(rs.getString("REMARK"));
				income.setTransectionDate(rs.getDate("TRANSECTION_DATE"));
			}

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

		return income;
	}
	@Override
	public ArrayList<Incomes> viewIncomesByUserId(int userId) {
		ArrayList<Incomes> al=null;
		Incomes income=null;
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfIncome.VIEW_INCOMES_BY_USER_ID);
			pstmt.setInt(1, userId);
			ResultSet rs = pstmt.executeQuery();
			
			boolean flag=true;
			while(rs.next())
			{
				if(flag)
				{
					al=new ArrayList<Incomes>();
					flag=false;
				}
				income = new Incomes();
				income.setIncId(rs.getInt("INC_ID"));
				income.setIncAc(rs.getString("INC_AC"));
				income.setUserID(rs.getInt("USER_ID"));
				income.setAmmount(rs.getDouble("AMOUNT"));
				income.setIncCatid(rs.getInt("INC_CATID"));
				income.setRecievBy(rs.getString("RECIVE_BY"));
				income.setRemark(rs.getString("REMARK"));
				income.setTransectionDate(rs.getDate("TRANSECTION_DATE"));
				al.add(income);
			}

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
        return al;

	}
	@Override
	public ArrayList<Incomes> viewIncomesByUserIdFromDate(int userId, Date from) {
		ArrayList<Incomes> al=null;
		Incomes income=null;
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfIncome.VIEW_INCOMES_BY_USER_ID_FROM_DATE);
			pstmt.setInt(1, userId);
			pstmt.setDate(2, from);
			ResultSet rs = pstmt.executeQuery();
			
			boolean flag=true;
			while(rs.next())
			{
				if(flag)
				{
					al=new ArrayList<Incomes>();
					flag=false;
				}
				income = new Incomes();
				income.setIncId(rs.getInt("INC_ID"));
				income.setIncAc(rs.getString("INC_AC"));
				income.setUserID(rs.getInt("USER_ID"));
				income.setAmmount(rs.getDouble("AMOUNT"));
				income.setIncCatid(rs.getInt("INC_CATID"));
				income.setRecievBy(rs.getString("RECIVE_BY"));
				income.setRemark(rs.getString("REMARK"));
				income.setTransectionDate(rs.getDate("TRANSECTION_DATE"));
				al.add(income);
			}

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
        return al;
	}
	@Override
	public ArrayList<Incomes> viewIncomesByUserIdToDate(int userId, Date to) {
		ArrayList<Incomes> al=null;
		Incomes income=null;
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfIncome.VIEW_INCOMES_BY_USER_ID_TO_DATE);
			pstmt.setInt(1, userId);
			pstmt.setDate(2, to);
			ResultSet rs = pstmt.executeQuery();
			
			boolean flag=true;
			while(rs.next())
			{
				if(flag)
				{
					al=new ArrayList<Incomes>();
					flag=false;
				}
				income = new Incomes();
				income.setIncId(rs.getInt("INC_ID"));
				income.setIncAc(rs.getString("INC_AC"));
				income.setUserID(rs.getInt("USER_ID"));
				income.setAmmount(rs.getDouble("AMOUNT"));
				income.setIncCatid(rs.getInt("INC_CATID"));
				income.setRecievBy(rs.getString("RECIVE_BY"));
				income.setRemark(rs.getString("REMARK"));
				income.setTransectionDate(rs.getDate("TRANSECTION_DATE"));
				al.add(income);
			}

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
        return al;
	}
	@Override
	public ArrayList<Incomes> viewIncomesByUserIdBetweenDates(int userId, Date from, Date to) {
		ArrayList<Incomes> al=null;
		Incomes income=null;
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfIncome.VIEW_INCOMES_BY_USER_ID_BETEWEEN_DATE);
			pstmt.setInt(1, userId);
			pstmt.setDate(2, from);
			pstmt.setDate(3, to);
			ResultSet rs = pstmt.executeQuery();
			
			boolean flag=true;
			while(rs.next())
			{
				if(flag)
				{
					al=new ArrayList<Incomes>();
					flag=false;
				}
				income = new Incomes();
				income.setIncId(rs.getInt("INC_ID"));
				income.setIncAc(rs.getString("INC_AC"));
				income.setUserID(rs.getInt("USER_ID"));
				income.setAmmount(rs.getDouble("AMOUNT"));
				income.setIncCatid(rs.getInt("INC_CATID"));
				income.setRecievBy(rs.getString("RECIVE_BY"));
				income.setRemark(rs.getString("REMARK"));
				income.setTransectionDate(rs.getDate("TRANSECTION_DATE"));
				al.add(income);
			}

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
        return al;
	}


}
