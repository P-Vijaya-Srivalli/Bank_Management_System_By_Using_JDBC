package com.bank;

import java.sql.Date;

import java.util.Scanner;

import com.bank.DTO.CustomerDetailsDTO;
import com.bank.service.AdminService;
import com.bank.service.CustomerService;

//Main class
public class App 
{
    public static void main( String[] args )
    {
    	
    	CustomerService customerService = new CustomerService();
    	
    	AdminService adminService=new AdminService();
    	
    	Scanner scanner=new Scanner(System.in);
    	
    	customerService.forSleep("*****WELCOME*****");
    	
    	System.out.println("Enter "
    			+ "\n 1.For  Customer Registration"
    			+ " \n 2.To Customer Login "
    			+ "\n 3. To Admin Login");
    	
    	int choice=scanner.nextInt();
    	
    	switch(choice)
    	{
    	case 1:
    		System.out.println("Customer Registration");
    		customerService.customerRegistration();
    		break;
    		
    	case 2:
    		System.out.println("Customer Login");
    		customerService.customerLogin();
    		break;
    		
    	case 3:
    		System.out.println("Admin Login");
    		adminService.adminLogin();
    		break;
    		
    	default:
    		System.out.println("Invalid Request");
    		break;
    	
    	}
    }
	
}