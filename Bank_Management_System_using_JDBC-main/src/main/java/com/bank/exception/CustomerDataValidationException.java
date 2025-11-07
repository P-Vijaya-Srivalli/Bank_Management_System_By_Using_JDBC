package com.bank.exception;

//Custom Exception
public class CustomerDataValidationException extends RuntimeException
{
	
	//attribute to display mssg for each exception type
 private String exceptionmsg;
 
 //Default constructor
public CustomerDataValidationException() 
{
	// TODO Auto-generated constructor stub
}

//Constructor
public CustomerDataValidationException(String exceptionmsg)
{
	super();
	this.exceptionmsg = exceptionmsg;
}

//Getters and setters
public String getExceptionmsg()
{
	return exceptionmsg;
}

public void setExceptionmsg(String exceptionmsg)
{
	this.exceptionmsg = exceptionmsg;
}


}