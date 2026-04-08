package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.bean.ExpenseCategory;
import com.bean.IncomeCategory;

public class ExpenseCategoryImplementation implements ExpenseCategoryInterface{

	Connection con=null;
	PreparedStatement pstmt =null;
	int executeUpdate=0;

	@Override
	public int add(ExpenseCategory exp) 
	{
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfExpenseCategory.ADD);
			pstmt.setString(1, exp.getExpCatName());
			pstmt.setString(2, exp.getExpCatDetails());
			pstmt.setInt(3, exp.getUserId());
			executeUpdate = pstmt.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return executeUpdate;
	}

	@Override
	public int update(ExpenseCategory exp) {
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfExpenseCategory.UPDATE);
			pstmt.setString(1, exp.getExpCatName());
			pstmt.setString(2, exp.getExpCatDetails());
			pstmt.setInt(3, exp.getExpCatid());
			executeUpdate = pstmt.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return executeUpdate;
	}

	@Override
	public int delete(int expcatidId) {
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfExpenseCategory.DELETE);
			pstmt.setInt(1, expcatidId);
			executeUpdate = pstmt.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return executeUpdate;
	}

	@Override
	public ArrayList<ExpenseCategory> getCatDetailsByUserId(int userID) {
		ArrayList<ExpenseCategory> al = new ArrayList<ExpenseCategory>();
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfExpenseCategory.GET_CATEGORYDETAILS_BY_USER_ID);
			pstmt.setInt(1, userID);
			ResultSet rs = pstmt.executeQuery();
			
			while(rs.next())
			{
				ExpenseCategory expenseCategory = new ExpenseCategory();
				expenseCategory.setExpCatid(rs.getInt("EXP_CATID"));
				expenseCategory.setExpCatName(rs.getString("EXP_CATNAME"));
				expenseCategory.setExpCatDetails(rs.getString("EXP_CATDETAILS"));
				expenseCategory.setUserId(rs.getInt("USER_ID"));
				al.add(expenseCategory);
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

		return al;
	}

	@Override
	public ExpenseCategory getCatDetailsByCatidId(int expCatidId) {
		ExpenseCategory expenseCategory = new ExpenseCategory();
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfExpenseCategory.GET_CATEGORYDETAILS_BY_CATID_ID);
			pstmt.setInt(1, expCatidId);
			ResultSet rs = pstmt.executeQuery();
			
			if(rs.next())
			{
				expenseCategory.setExpCatid(rs.getInt("EXP_CATID"));
				expenseCategory.setExpCatName(rs.getString("EXP_CATNAME"));
				expenseCategory.setExpCatDetails(rs.getString("EXP_CATDETAILS"));
				expenseCategory.setUserId(rs.getInt("USER_ID"));
			}
			else
			{
				System.out.println("wrong userID");
				System.exit(0);
			}
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

		return expenseCategory;
	}

}
