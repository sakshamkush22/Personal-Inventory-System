package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.bean.IncomeCategory;

public class IncomeCategoryImplementation implements IncomeCategoryInterface
{
	Connection con=null;
	PreparedStatement pstmt =null;
	int executeUpdate=0;

	@Override
	public int add(IncomeCategory inc) 
	{
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfIncomeCategory.ADD);
			pstmt.setString(1, inc.getIncCatName());
			pstmt.setString(2, inc.getIncCatDetails());
			pstmt.setInt(3, inc.getUserId());
			executeUpdate = pstmt.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return executeUpdate;

	}

	@Override
	public int update(IncomeCategory inc) 
	{
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfIncomeCategory.UPDATE);
			pstmt.setString(1, inc.getIncCatName());
			pstmt.setString(2, inc.getIncCatDetails());
			pstmt.setInt(3, inc.getIncCatid());
			executeUpdate = pstmt.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return executeUpdate;
		
	}

	@Override
	public int delete(int incCatidId)
	{
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfIncomeCategory.DELETE);
			pstmt.setInt(1, incCatidId);
			executeUpdate = pstmt.executeUpdate();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		return executeUpdate;
	}

	@Override
	public ArrayList<IncomeCategory> getCatDetailsByUserId(int userID) {
		
		ArrayList<IncomeCategory> al = new ArrayList<IncomeCategory>();
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfIncomeCategory.GET_CATEGORYDETAILS_BY_USER_ID);
			pstmt.setInt(1, userID);
			ResultSet rs = pstmt.executeQuery();
			
			while(rs.next())
			{
				IncomeCategory incomeCategory = new IncomeCategory();
				incomeCategory.setIncCatid(rs.getInt("INC_CATID"));
				incomeCategory.setIncCatName(rs.getString("INC_CATNAME"));
				incomeCategory.setIncCatDetails(rs.getString("INC_CATDETAILS"));
				incomeCategory.setUserId(rs.getInt("USER_ID"));
				al.add(incomeCategory);
			}
			
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}

		return al;
	}

	@Override
	public IncomeCategory getCatDetailsByCatidId(int incCatidId) {
		IncomeCategory incomeCategory = new IncomeCategory();
		try
		{
			con = MyConnection.getConnection();
			pstmt = con.prepareStatement(SQLConstrantsOfIncomeCategory.GET_CATEGORYDETAILS_BY_CATID_ID);
			pstmt.setInt(1, incCatidId);
			ResultSet rs = pstmt.executeQuery();
			
			if(rs.next())
			{
				incomeCategory.setIncCatid(rs.getInt("INC_CATID"));
				incomeCategory.setIncCatName(rs.getString("INC_CATNAME"));
				incomeCategory.setIncCatDetails(rs.getString("INC_CATDETAILS"));
				incomeCategory.setUserId(rs.getInt("USER_ID"));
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

		return incomeCategory;
	}

}
