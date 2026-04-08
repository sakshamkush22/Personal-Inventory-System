package com.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.bean.Expense;
import com.bean.Incomes;

public class ExpenseImplementation implements ExpenseInterface{
	Connection con =null;
	PreparedStatement pstmt;
	int executeUpdate;

	@Override
	public int addExpense(Expense expense) {
		try
		{
			con = MyConnection.getConnection();
			pstmt= con.prepareStatement(SQLConstrantsExpense.ADD_EXPENSE);
			pstmt.setString(1, expense.getExpAc());
			pstmt.setInt(2, expense.getUserId());
			pstmt.setInt(3, expense.getCatid());	
			pstmt.setDouble(4, expense.getAmmount());
			pstmt.setDate(5, (Date) expense.getTransectionDate());
			pstmt.setString(6, expense.getPayBy());
			pstmt.setString(7, expense.getDetails());

			executeUpdate = pstmt.executeUpdate();		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return executeUpdate;
	}

	@Override
	public int updateExpense(Expense expense) {
		try
		{
			con = MyConnection.getConnection();
			pstmt= con.prepareStatement(SQLConstrantsExpense.UPDATE_EXPENSE);
			pstmt.setString(1, expense.getExpAc());
			pstmt.setInt(2, expense.getUserId());
			pstmt.setInt(3, expense.getCatid());	
			pstmt.setDouble(4, expense.getAmmount());
			pstmt.setDate(5, (Date) expense.getTransectionDate());
			pstmt.setString(6, expense.getPayBy());
			pstmt.setString(7, expense.getDetails());
			pstmt.setInt(8, expense.getExpId());
			executeUpdate = pstmt.executeUpdate();		
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return executeUpdate;
	}

	@Override
	public int deleteExpense(int incId) {
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsExpense.DELETE_EXPENSE);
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
	public Expense viewExpenseById(int incId) {
		Expense expense=null;
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsExpense.VIEW_EXPENSE_BY_ID);
			pstmt.setInt(1, incId);
			ResultSet rs = pstmt.executeQuery();

			if(rs.next())
			{
				expense = new Expense();
				expense.setExpId(rs.getInt("EXP_ID"));
				expense.setExpAc(rs.getString("EXP_AC"));
				expense.setUserId(rs.getInt("USER_ID"));
				expense.setAmmount(rs.getDouble("AMOUNT"));
				expense.setCatid(rs.getInt("CATID"));
				expense.setPayBy(rs.getString("PAY_BY"));
				expense.setDetails(rs.getString("DETAILS"));
				expense.setTransectionDate(rs.getDate("TRANSECTION_DATE"));
			}

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

		return expense;
	}

	@Override
	public ArrayList<Expense> viewExpenseByUserId(int userId) {
		ArrayList<Expense> al=null;
		Expense expense=null;
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsExpense.VIEW_EXPENSE_BY_USER_ID);
			pstmt.setInt(1, userId);
			ResultSet rs = pstmt.executeQuery();

			boolean flag=true;
			while(rs.next())
			{
				if(flag)
				{
					al=new ArrayList<Expense>();
					flag=false;
				}
				expense = new Expense();
				expense.setExpId(rs.getInt("EXP_ID"));
				expense.setExpAc(rs.getString("EXP_AC"));
				expense.setUserId(rs.getInt("USER_ID"));
				expense.setAmmount(rs.getDouble("AMOUNT"));
				expense.setCatid(rs.getInt("CATID"));
				expense.setPayBy(rs.getString("PAY_BY"));
				expense.setDetails(rs.getString("DETAILS"));
				expense.setTransectionDate(rs.getDate("TRANSECTION_DATE"));
				al.add(expense);
			}

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return al;
	}

	@Override
	public ArrayList<Expense> viewExpenseByUserIdFromDate(int userId, Date from) {
		ArrayList<Expense> al=null;
		Expense expense=null;
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsExpense.VIEW_EXPENSE_BY_USER_ID_FROM_DATE);
			pstmt.setInt(1, userId);
			pstmt.setDate(2, from);
			ResultSet rs = pstmt.executeQuery();

			boolean flag=true;
			while(rs.next())
			{
				if(flag)
				{
					al=new ArrayList<Expense>();
					flag=false;
				}
				expense = new Expense();
				expense.setExpId(rs.getInt("EXP_ID"));
				expense.setExpAc(rs.getString("EXP_AC"));
				expense.setUserId(rs.getInt("USER_ID"));
				expense.setAmmount(rs.getDouble("AMOUNT"));
				expense.setCatid(rs.getInt("CATID"));
				expense.setPayBy(rs.getString("PAY_BY"));
				expense.setDetails(rs.getString("DETAILS"));
				expense.setTransectionDate(rs.getDate("TRANSECTION_DATE"));
				al.add(expense);
			}

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return al;
	}

	@Override
	public ArrayList<Expense> viewExpenseByUserIdToDate(int userId, Date to) {
		ArrayList<Expense> al=null;
		Expense expense=null;
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsExpense.VIEW_EXPENSE_BY_USER_ID_TO_DATE);
			pstmt.setInt(1, userId);
			pstmt.setDate(2, to);
			ResultSet rs = pstmt.executeQuery();

			boolean flag=true;
			while(rs.next())
			{
				if(flag)
				{
					al=new ArrayList<Expense>();
					flag=false;
				}
				expense = new Expense();
				expense.setExpId(rs.getInt("EXP_ID"));
				expense.setExpAc(rs.getString("EXP_AC"));
				expense.setUserId(rs.getInt("USER_ID"));
				expense.setAmmount(rs.getDouble("AMOUNT"));
				expense.setCatid(rs.getInt("CATID"));
				expense.setPayBy(rs.getString("PAY_BY"));
				expense.setDetails(rs.getString("DETAILS"));
				expense.setTransectionDate(rs.getDate("TRANSECTION_DATE"));
				al.add(expense);
			}

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return al;
	}

	@Override
	public ArrayList<Expense> viewExpenseByUserIdBetweenDates(int userId, Date from, Date to) {
		ArrayList<Expense> al=null;
		Expense expense=null;
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsExpense.VIEW_EXPENSE_BY_USER_ID_FROM_DATE);
			pstmt.setInt(1, userId);
			pstmt.setDate(2, from);
			pstmt.setDate(3, to);
			ResultSet rs = pstmt.executeQuery();

			boolean flag=true;
			while(rs.next())
			{
				if(flag)
				{
					al=new ArrayList<Expense>();
					flag=false;
				}
				expense = new Expense();
				expense.setExpId(rs.getInt("EXP_ID"));
				expense.setExpAc(rs.getString("EXP_AC"));
				expense.setUserId(rs.getInt("USER_ID"));
				expense.setAmmount(rs.getDouble("AMOUNT"));
				expense.setCatid(rs.getInt("CATID"));
				expense.setPayBy(rs.getString("PAY_BY"));
				expense.setDetails(rs.getString("DETAILS"));
				expense.setTransectionDate(rs.getDate("TRANSECTION_DATE"));
				al.add(expense);
			}

		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return al;
	}
}
