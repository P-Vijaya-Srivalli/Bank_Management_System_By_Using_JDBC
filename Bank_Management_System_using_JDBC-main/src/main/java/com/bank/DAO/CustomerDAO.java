package com.bank.DAO;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.bank.DTO.CustomerDetailsDTO;

public class CustomerDAO // Perform Crud Operations
{
	//Communicating  queries to database
	
	private static final String url="jdbc:mysql://localhost:3307/bank_management_system?user=root&password=root";//url of mysql database
	
	private static final String insert_customer_details="insert into customer_details(name, mobile_number, aadhar_number,emailid, address, gender, pan_number, date_of_birth,amount) values(?,?,?,?,?,?,?,?,?)";
	
	private static final String get_customer_details_by_using_mobile_number="select * from customer_details where mobile_number=?";
	
	private static final String get_customer_details_by_using_emailid="select * from customer_details where emailid=?";
	
	private static final String get_customer_details_by_using_account_number="select * from customer_details where account_number=?";
	
	private static final String customer_login="select * from customer_details where emailid=? and pin=?";
	
	private static final String update_customer_amount_by_using_account_number="update customer_details set amount=? where account_number=?";

	private static final String update_pin_by_account_number = "update customer_details SET pin = ? where account_number = ?";
	
	private static final String update_customer_details_by_account_number = "update customer_details set address = ?, emailid = ?  where account_number = ?";

	private static final String update_account_closing_request = "update customer_details set status='close' where account_number = ?";
	
	private static final String get_all_customer_details="select *  from customer_details";

	private static final String get_pending_customer_details="select *  from customer_details where account_number is null and pin is null";
	
	private static final String update_account_pin_by_using_emailid="update customer_details set account_number=?,pin=? where emailid=?";
	
	private static final String delete_customer_by_emailid="delete from customer_details where emailid=?";
	
	private static final String get_closed_customer_details = "select * from customer_details where status = 'close'";

	//----------------------------------------------------------------------------------------------------------------
	
	//insert Customer Details Method
	public void insertCustomerDetails(CustomerDetailsDTO customerDetailsDTO)
	
	//customer details object is given to this method to get the details of the customer
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection=DriverManager.getConnection(url);
			
			PreparedStatement preparedStatement=connection.prepareStatement(insert_customer_details);
			
			//set the values to place holders 
			//get the values from customerDetailsDTO
			
			preparedStatement.setString(1,customerDetailsDTO.getCustomername());
			preparedStatement.setLong(2,customerDetailsDTO.getMobilenumber());
			preparedStatement.setLong(3,customerDetailsDTO.getAadharnumber());
			preparedStatement.setString(4,customerDetailsDTO.getEmailid());
			preparedStatement.setString(5,customerDetailsDTO.getAddress());
			preparedStatement.setString(6,customerDetailsDTO.getGender());
			preparedStatement.setString(7,customerDetailsDTO.getPannumber());
			preparedStatement.setDate(8,customerDetailsDTO.getDateofbirth());
			preparedStatement.setDouble(9,customerDetailsDTO.getAmount());
			
			//no need to set values for account number and pin
			
			int result=preparedStatement.executeUpdate();//exceute Update because of insertion query it will return int type of data 
			
			System.out.println("Data is Inserted Successfully : "+result);//if result is 1 that means the data is inserted in db
		} 
		
		catch (ClassNotFoundException e)
		{
		
		}
		catch (SQLException e)
		{
			
		}
	}
	//-------------------------------------------------------------------------------------------------------------
	
	//select Customer Details By Using Email id and Pin Method
	public CustomerDetailsDTO selectCustomerDetailsByUsingEmailIdAndPin(String emailid,int pin)
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection=DriverManager.getConnection(url);
			
			PreparedStatement preparedStatement=connection.prepareStatement(customer_login);
			
			preparedStatement.setString(1,emailid);
			preparedStatement.setInt(2, pin);
			
			ResultSet resultSet= preparedStatement.executeQuery();//exceute query because of selection query it will return resultset type of data 
			
			if(resultSet.next())
			{
				CustomerDetailsDTO customerDetailsDTO=new CustomerDetailsDTO();
				
				customerDetailsDTO.setCustomername(resultSet.getString(1));
				
				customerDetailsDTO.setAddress(resultSet.getString("address"));
				
				customerDetailsDTO.setEmailid(resultSet.getString("emailid"));
				
				customerDetailsDTO.setGender(resultSet.getString("gender"));
				
				customerDetailsDTO.setAccountnumber(resultSet.getInt("account_number"));
				
				customerDetailsDTO.setPin(resultSet.getInt("pin"));
				
				return customerDetailsDTO; // if true the data is present for the customer for the given email id and password
			}
			else
			{
				return null;
			}
		} 
		catch (ClassNotFoundException e)
		{
		
		}
		catch (SQLException e)
		{
			
		}
		return null;
	}

	//---------------------------------------------------------------------------------------------------------
	//for mobile number validation 
	// to check if the mobile number already exists or not
	public boolean getCustomerDetailsByUsingMobileNumber(long mobilenumber)
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection=DriverManager.getConnection(url);
			
			PreparedStatement preparedStatement=connection.prepareStatement(get_customer_details_by_using_mobile_number);
			
			preparedStatement.setLong(1,mobilenumber);
			
			ResultSet resultSet= preparedStatement.executeQuery();
			
			if(resultSet.next())
			{
				return true; // if true the data is present for the customer for the given mobile number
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

	
	//---------------------------------------------------------------------------------------------------------------
	public boolean getCustomerDetailsByUsingEmailid(String emailid) 
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection=DriverManager.getConnection(url);
			
			PreparedStatement preparedStatement=connection.prepareStatement(get_customer_details_by_using_emailid);
			
			preparedStatement.setString(1,emailid);
			
			ResultSet resultSet= preparedStatement.executeQuery();
			
			if(resultSet.next())
			{
				return true; // if true the data is present for the customer for the given emailid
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
	//----------------------------------------------------------------------------------------------------------------

	public CustomerDetailsDTO getCustomerDetailsByUsingAccountNumber(int accountnumber) 
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection=DriverManager.getConnection(url);
			
			PreparedStatement preparedStatement=connection.prepareStatement(get_customer_details_by_using_account_number);
			
		
			preparedStatement.setInt(1, accountnumber);
			
			ResultSet resultSet= preparedStatement.executeQuery();
			
			if(resultSet.next())
			{
				CustomerDetailsDTO customerDetailsDTO=new CustomerDetailsDTO();
				
				customerDetailsDTO.setAmount(resultSet.getDouble("Amount"));
				
				return customerDetailsDTO; // if true the data is present for the customer for the given account number
			}
			else
			{
				return null;
			}
		} 
		catch (ClassNotFoundException e)
		{
			e.printStackTrace();
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
		return null;
	}
	//-------------------------------------------------------------------------------------------------------
	public boolean updateAmountByUsingAccountNumber(int accountnumber,double amount)
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection connection=DriverManager.getConnection(url);
			
			PreparedStatement preparedStatement=connection.prepareStatement(update_customer_amount_by_using_account_number);
			
			preparedStatement.setDouble(1, amount);
			preparedStatement.setInt(2, accountnumber);
			
			int result= preparedStatement.executeUpdate();
			System.out.println(result);
			if(result>0)
			{
				
				return true; 
			}
			else
			{
				return false;
			}
		} 
		catch (ClassNotFoundException e)
		{
			e.printStackTrace();
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
		return false;
	}
	
	//-----------------------------------------------------------------------------------------------------------
	
	// Method to update PIN
	public boolean updatePinByAccountNumber(int accountNumber, int newPin)
	{
	    try 
	    {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        
	        Connection connection = DriverManager.getConnection(url);
	        
	        PreparedStatement preparedStatement = connection.prepareStatement(update_pin_by_account_number);

	        preparedStatement.setInt(1, newPin);
	        preparedStatement.setInt(2, accountNumber);

	        int result = preparedStatement.executeUpdate();
	        
	        if(result>0)
			{
				
				return true; 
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
//------------------------------------------------------------------------------------------------------------
	// Method to update address and email
	public boolean updateCustomerDetailsByAccountNumber(int accountNumber, String newAddress, String newEmail)
	{
	    try 
	    {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        
	        Connection connection = DriverManager.getConnection(url);
	        
	        PreparedStatement preparedStatement = connection.prepareStatement(update_customer_details_by_account_number);

	        preparedStatement.setString(1, newAddress);
	        preparedStatement.setString(2, newEmail);
	        preparedStatement.setInt(3, accountNumber);

	        int result = preparedStatement.executeUpdate();
	        if(result>0)
			{
				
				return true; 
			}
			else
			{
				return false;
			}
	      
	    }catch (ClassNotFoundException e)
		{
		
		}
		catch (SQLException e)
		{
			
		}
	    return false;
	}
//------------------------------------------------------------------------------------------------------------
	// Method to send account closing request
	public boolean sendAccountClosingRequest(int accountNumber) {
	    try {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        
	        Connection connection = DriverManager.getConnection(url);
	        
	        PreparedStatement preparedStatement = connection.prepareStatement(update_account_closing_request);

	        preparedStatement.setInt(1, accountNumber);

	        int result = preparedStatement.executeUpdate();

	        if(result>0)
			{
				
				return true; 
			}
			else
			{
				return false;
			}
	      
	    } catch (ClassNotFoundException e)
		{
		
		}
		catch (SQLException e)
		{
			
		}
	    return false;
	}
	//-------------------------------------------------------------------------------------------------------
	//getAllCustomerDetails
	public List<CustomerDetailsDTO> getAllCustomerDetails()
	{
		try
		{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection connection=DriverManager.getConnection(url);
		
		PreparedStatement preparedStatement=connection.prepareStatement(get_all_customer_details);
		
		ResultSet resultSet= preparedStatement.executeQuery();
		
		List<CustomerDetailsDTO> listofCustomerDetails=new ArrayList<CustomerDetailsDTO>();
		
		if(resultSet.isBeforeFirst())
		{
			while(resultSet.next())	
			{
				
			CustomerDetailsDTO customerDetailsDTO=new CustomerDetailsDTO();
			
			customerDetailsDTO.setCustomername(resultSet.getString("name"));
			customerDetailsDTO.setAccountnumber(resultSet.getInt("account_number"));
			customerDetailsDTO.setAmount(resultSet.getDouble("amount"));
			customerDetailsDTO.setAddress(resultSet.getString("address"));
			
			listofCustomerDetails.add(customerDetailsDTO);
			
			}
			
		return listofCustomerDetails;
		}
		
		else
		{
			return null;
		}
	} 
	catch (ClassNotFoundException e)
	{
	
	}
	catch (SQLException e)
	{
		
	}
	return null;
	}
	
	
	//----------------------------------------------------------------------------------------------------
	//getPendingCustomerDetails
	public List<CustomerDetailsDTO> getPendingCustomerDetails() 
	{
		try
		{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection connection=DriverManager.getConnection(url);
		
		PreparedStatement preparedStatement=connection.prepareStatement(get_pending_customer_details);
		
		ResultSet resultSet= preparedStatement.executeQuery();
		
		List<CustomerDetailsDTO> listofCustomerDetails=new ArrayList<CustomerDetailsDTO>();
		
		if(resultSet.isBeforeFirst())
		{
			while(resultSet.next())
			{
			CustomerDetailsDTO customerDetailsDTO=new CustomerDetailsDTO();
			
			customerDetailsDTO.setCustomername(resultSet.getString("name"));
			customerDetailsDTO.setAmount(resultSet.getDouble("amount"));
			customerDetailsDTO.setAddress(resultSet.getString("address"));
			customerDetailsDTO.setEmailid(resultSet.getString("emailid"));
			
			listofCustomerDetails.add(customerDetailsDTO);
			}
			
		return listofCustomerDetails;
		}
		
		else
		{
			return null;
		}
	} 
	catch (ClassNotFoundException e)
	{
	
	}
	catch (SQLException e)
	{
		
	}
	return null;
	}
	
	//------------------------------------------------------------------------------------------
	
	public boolean updateAccountNumberAndPinNumberByUsingEmailid(int accountnumber,int pin,String emailid)
	{
		try
		{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection connection=DriverManager.getConnection(url);
		
		PreparedStatement preparedStatement=connection.prepareStatement(update_account_pin_by_using_emailid);
		
		preparedStatement.setInt(1, accountnumber);
		preparedStatement.setInt(2, pin);
		preparedStatement.setString(3, emailid);
		
		 int result = preparedStatement.executeUpdate();

	        if(result>0)
			{
				
				return true; 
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
	//------------------------------------------------------------------------------------------
	
	public List<CustomerDetailsDTO> getClosedCustomerDetails() 
	{
	   
	    try
		{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		Connection connection=DriverManager.getConnection(url);
		
	         PreparedStatement preparedStatement = connection.prepareStatement(get_closed_customer_details);
	    		
	         ResultSet resultSet = preparedStatement.executeQuery();
	         
	         List<CustomerDetailsDTO> closedCustomers = new ArrayList<CustomerDetailsDTO>();


	 		if(resultSet.isBeforeFirst())
	 		{
	 		
	        	while (resultSet.next())
	        	{
	            CustomerDetailsDTO customerDetailsDTO = new CustomerDetailsDTO();
	            
	            customerDetailsDTO.setCustomername(resultSet.getString("name"));
				customerDetailsDTO.setMobilenumber(resultSet.getLong("mobile_number"));
				customerDetailsDTO.setAadharnumber(resultSet.getLong("aadhar_number"));
				customerDetailsDTO.setEmailid(resultSet.getString("emailid"));
				customerDetailsDTO.setAddress(resultSet.getString("address"));
				customerDetailsDTO.setGender(resultSet.getString("gender"));
				customerDetailsDTO.setPannumber(resultSet.getString("pan_number"));
				customerDetailsDTO.setAmount(resultSet.getDouble("amount"));
	            
	            closedCustomers.add(customerDetailsDTO);
	        	}
	        	return closedCustomers;
	 		}
		}
	         catch (SQLException e)
	         {
	        	 e.printStackTrace();
	         }
	    	catch (ClassNotFoundException e)
    		{
	    		e.printStackTrace();
    		}
		return null;
	   
	}

	//------------------------------------------------------------------------------------------
	
	public boolean deleteCustomerByEmailId(String emailid) 
	{
	    try 
	    {
	        Class.forName("com.mysql.cj.jdbc.Driver");
	        
	        Connection connection = DriverManager.getConnection(url);
	        
	        
			PreparedStatement preparedStatement = connection.prepareStatement(delete_customer_by_emailid);
	        
	        preparedStatement.setString(1, emailid);
	        
	        int result = preparedStatement.executeUpdate();
	        
	        if(result>0)
			{
				
				return true; 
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
