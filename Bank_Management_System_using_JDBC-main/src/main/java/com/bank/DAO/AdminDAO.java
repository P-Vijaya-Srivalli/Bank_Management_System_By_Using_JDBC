package com.bank.DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class AdminDAO 
{

	private static final String url="jdbc:mysql://localhost:3307/bank_management_system?user=root&password=root";

	private static final String adminlogin="select * from admin_details where admin_emailid=? and admin_password=?";
	
	public boolean getAdminDetailsByUsingEmailidAndPassword(String emailid,String password) 
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection=DriverManager.getConnection(url);
			
			PreparedStatement preparedStatement=connection.prepareStatement(adminlogin);
			
			preparedStatement.setString(1,emailid);
			preparedStatement.setString(2,password);
			
			ResultSet resultSet= preparedStatement.executeQuery();
			
			if(resultSet.next())
			{
				return true; // if true the data is present for the customer for the given emailid and password
			}
			else
			{
				return false;
			}
		} 
		catch (ClassNotFoundException e)
		{
		
		}
		catch (SQLException e)
		{
			
		}
		return false;
	}
}
