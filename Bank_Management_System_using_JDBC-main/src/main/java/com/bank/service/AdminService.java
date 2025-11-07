package com.bank.service;

import java.util.List;
import java.util.Random;
import java.util.Scanner;

import com.bank.DAO.AdminDAO;
import com.bank.DAO.CustomerDAO;
import com.bank.DTO.CustomerDetailsDTO;

public class AdminService
{
	Scanner sc=new Scanner(System.in);
	
	AdminDAO adminDAO=new AdminDAO();
	
	CustomerDAO customerDAO=new CustomerDAO();
	
	public void adminLogin()
	{
		System.out.println("Enter admin emailid");
		String emailid=sc.next();
		
		System.out.println("Enter admin password");
		String password=sc.next();
		
		if(adminDAO.getAdminDetailsByUsingEmailidAndPassword(emailid, password))
		{
			System.out.println("Enter "
					+ "\n 1.To Accept Account Request"
					+ "\n 2.To Accept Closing Request"
					+ "\n 3.To Get All Customer Details");
			
			int choice=sc.nextInt();
			
			switch(choice)
			{
			case 1:
				System.out.println("Accept Account Request");
				acceptAccountRequest();//get customers who are only registered(accnu is null and pin is null)
				break;
				
			case 2:
				System.out.println("Accept Closing Request");
				acceptClosingRequest();
				break;
				
			case 3:
				System.out.println("Getting  All Customer Details");
				getAllCustomerDetails();
				break;	
				
			default:
				System.out.println("Invalid choice");
				break;
				
			}
		}
		
		else
		{
			System.out.println("Invalid Emailid and password");
		}
	}	
	
	//--------------------------------------------------------------------------
		
		public void acceptClosingRequest() 
		{
	    List<CustomerDetailsDTO> closedCustomerDetails = customerDAO.getClosedCustomerDetails();

	    if (closedCustomerDetails == null || closedCustomerDetails.isEmpty()) 
	    {
	        System.out.println("No customers found with status 'closed'.");
	        return;
	    }
	    	try
			{
			closedCustomerDetails.forEach((customerdetails)->
			{
				int indexOf=closedCustomerDetails.indexOf(customerdetails);
				int s=indexOf+1;
				System.out.println("S.No :"+s);
        
				System.out.println("-------------------------------------");
				System.out.println("Customer Name is "+customerdetails.getCustomername());
				System.out.println("Customer Mobile Number is "+customerdetails.getMobilenumber());
				System.out.println("Customer Aadhar Number is"+customerdetails.getAadharnumber());
				System.out.println("Customer Email Id  is "+customerdetails.getEmailid());
				System.out.println("Customer Address is "+customerdetails.getAddress());
				System.out.println("Customer Gender is "+customerdetails.getGender());
				System.out.println("Customer Pan Number is"+customerdetails.getPannumber());
				System.out.println("Customer Amount is"+customerdetails.getAmount());
				System.out.println("-------------------------------------");
			});

	        // Prompt user to select a customer by serial number
	        System.out.println("Enter S.No to delete the customer record:");
	        int selectedSerialNo = sc.nextInt();

	        CustomerDetailsDTO selectedCustomer = closedCustomerDetails.get(selectedSerialNo - 1);
	        String emailId = selectedCustomer.getEmailid();

	        boolean isDeleted = customerDAO.deleteCustomerByEmailId(emailId);

	        if (isDeleted) 
	        {
	            System.out.println("Customer record deleted successfully.");
	        }
	        else 
	        {
	            System.out.println("Failed to delete the customer record.");
	        }
		}
	    catch (Exception e) 
	    {
	        System.out.println("An error occurred: " + e.getMessage());
	    }
	}

	//-----------------------------------------------------------------------------------
		public void getAllCustomerDetails()
		{
	
			List<CustomerDetailsDTO> allCustomerDetails=customerDAO.getAllCustomerDetails();
			
			allCustomerDetails.forEach((customerdetails)->
			{
				System.out.println("-------------------------------------");
				System.out.println("Customer Name is "+customerdetails.getCustomername());
				System.out.println("Customer Mobile Number is "+customerdetails.getMobilenumber());
				System.out.println("Customer Aadhar Number is"+customerdetails.getAadharnumber());
				System.out.println("Customer Email Id  is "+customerdetails.getEmailid());
				System.out.println("Customer Address is "+customerdetails.getAddress());
				System.out.println("Customer Gender is "+customerdetails.getGender());
				System.out.println("Customer Pan Number is"+customerdetails.getPannumber());
				System.out.println("Customer Amount is"+customerdetails.getAmount());
				System.out.println("Customer Account Number is "+customerdetails.getAccountnumber());
				System.out.println("-------------------------------------");
			});
			
		}
	//-----------------------------------------------------------------------------------
		public void acceptAccountRequest()
		{
			List<CustomerDetailsDTO> pendingCustomerDetails=customerDAO.getPendingCustomerDetails();
			
			try
			{
				pendingCustomerDetails.forEach((customerdetails)->
				{
					
					int indexOf=pendingCustomerDetails.indexOf(customerdetails);
					int s=indexOf+1;
					
					System.out.println("S.No :"+s);
					
					System.out.println("-------------------------------------");
					System.out.println("Customer Name is "+customerdetails.getCustomername());
					System.out.println("Customer Mobile Number is "+customerdetails.getMobilenumber());
					System.out.println("Customer Aadhar Number is"+customerdetails.getAadharnumber());
					System.out.println("Customer Email Id  is "+customerdetails.getEmailid());
					System.out.println("Customer Address is "+customerdetails.getAddress());
					System.out.println("Customer Gender is "+customerdetails.getGender());
					System.out.println("Customer Pan Number is"+customerdetails.getPannumber());
					System.out.println("Customer Amount is"+customerdetails.getAmount());
					System.out.println("-------------------------------------");
				});
				
				System.out.println("Enter S.No To Generate Account Number and Pin Number");
				int selectObject=sc.nextInt();
				
				CustomerDetailsDTO detailsDTO=pendingCustomerDetails.get(selectObject-1);
				Random random=new Random();
				
				int account=random.nextInt(10000000);
				if(account<1000000)
				{
					account+=1000000;
				}
				
				int pin=random.nextInt(10000);
				if(pin<1000)
				{
					pin+=1000;
				}
				if(customerDAO.updateAccountNumberAndPinNumberByUsingEmailid(account, pin, detailsDTO.getEmailid()))
				{
					System.out.println("Account Number and Pin is Updated");
					System.out.println("Your account Number is :"+account);
					System.out.println("Your pin is :"+pin);
				}
				else
				{
					System.out.println("Your account Number and Pin not Updated");
				}
			}
			
			catch(NullPointerException e)
			{
				System.out.println("No Data Found");
			}
		}
		//-----------------------------------------------------------------------------------
		

}
