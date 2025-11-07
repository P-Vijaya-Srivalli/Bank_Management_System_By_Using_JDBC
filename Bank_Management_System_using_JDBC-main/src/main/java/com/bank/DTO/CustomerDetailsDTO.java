package com.bank.DTO;

import java.sql.Date;

//java bean class
public class CustomerDetailsDTO
{
	//Attributes Taken from Customer
   private String customername;
   private long mobilenumber,aadharnumber;
   private String emailid,address,gender,pannumber;
   private Date dateofbirth;
   private double amount;
   private int accountnumber,pin;
   
   
	public CustomerDetailsDTO(String customername, long mobilenumber, long aadharnumber, String emailid, String address,
		String gender, String pannumber, Date dateofbirth, double amount, int accountnumber, int pin) 
	{
	
	this.customername = customername;
	this.mobilenumber = mobilenumber;
	this.aadharnumber = aadharnumber;
	this.emailid = emailid;
	this.address = address;
	this.gender = gender;
	this.pannumber = pannumber;
	this.dateofbirth = dateofbirth;
	this.amount = amount;
	this.accountnumber = accountnumber;
	this.pin = pin;

}

	public CustomerDetailsDTO() {
	// TODO Auto-generated constructor stub
}
	
	public int getAccountnumber() {
		return accountnumber;
	}

	public void setAccountnumber(int accountnumber) {
		this.accountnumber = accountnumber;
	}

	public int getPin() {
		return pin;
	}

	public void setPin(int pin) {
		this.pin = pin;
	}

	public String getCustomername()
	{
		return customername;
	}
	public void setCustomername(String customername)
	{
		this.customername = customername;
	}
	public long getMobilenumber()
	{
		return mobilenumber;
	}
	public void setMobilenumber(long mobilenumber)
	{
		this.mobilenumber = mobilenumber;
	}
	public long getAadharnumber()
	{
		return aadharnumber;
	}
	public void setAadharnumber(long aadharnumber)
	{
		this.aadharnumber = aadharnumber;
	}
	public String getEmailid()
	{
		return emailid;
	}
	public void setEmailid(String emailid)
	{
		this.emailid = emailid;
	}
	public String getAddress()
	{
		return address;
	}
	public void setAddress(String address)
	{
		this.address = address;
	}
	public String getGender()
	{
		return gender;
	}
	public void setGender(String gender)
	{
		this.gender = gender;
	}
	public String getPannumber()
	{
		return pannumber;
	}
	public void setPannumber(String pannumber)
	{
		this.pannumber = pannumber;
	}
	public Date getDateofbirth()
	{
		return dateofbirth;
	}
	public void setDateofbirth(Date dateofbirth)
	{
		this.dateofbirth = dateofbirth;
	}
	public double getAmount()
	{
		return amount;
	}
	public void setAmount(double amount)
	{
		this.amount = amount;
	}

	@Override
	public String toString() {
		return "CustomerDetailsDTO [customername=" + customername + ", mobilenumber=" + mobilenumber + ", aadharnumber="
				+ aadharnumber + ", emailid=" + emailid + ", address=" + address + ", gender=" + gender + ", pannumber="
				+ pannumber + ", dateofbirth=" + dateofbirth + ", amount=" + amount + ", accountnumber=" + accountnumber
				+ ", pin=" + pin + "]";
	}
	
	
}