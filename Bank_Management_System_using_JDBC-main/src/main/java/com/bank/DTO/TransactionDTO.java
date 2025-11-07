package com.bank.DTO;

import java.sql.Date;
import java.sql.Time;

public class TransactionDTO
{
    private int transactionId;
    private double transactionAmount;
    private Date transactionDate;
    private Time transactionTime;
    private double balanceAmount;
    private int customerAccountNumber;
    private String transactionType; 
    
    public TransactionDTO(int transactionId, double transactionAmount, Date transactionDate, Time transactionTime,
			double balanceAmount, int customerAccountNumber, String transactionType) 
    {
		
		this.transactionId = transactionId;
		this.transactionAmount = transactionAmount;
		this.transactionDate = transactionDate;
		this.transactionTime = transactionTime;
		this.balanceAmount = balanceAmount;
		this.customerAccountNumber = customerAccountNumber;
		this.transactionType = transactionType;
	}
    
	public TransactionDTO()
	{
		// TODO Auto-generated constructor stub
	}
	
	// Getters and setters
    public int getTransactionId() {
        return transactionId;
    }
    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }
    public double getTransactionAmount() {
        return transactionAmount;
    }
    public void setTransactionAmount(double transactionAmount) {
        this.transactionAmount = transactionAmount;
    }
    public Date getTransactionDate() {
        return transactionDate;
    }
    public void setTransactionDate(Date transactionDate) {
        this.transactionDate = transactionDate;
    }
    public Time getTransactionTime() {
        return transactionTime;
    }
    public void setTransactionTime(Time transactionTime) {
        this.transactionTime = transactionTime;
    }
    public double getBalanceAmount() {
        return balanceAmount;
    }
    public void setBalanceAmount(double balanceAmount) {
        this.balanceAmount = balanceAmount;
    }
    public int getCustomerAccountNumber() {
        return customerAccountNumber;
    }
    public void setCustomerAccountNumber(int customerAccountNumber) {
        this.customerAccountNumber = customerAccountNumber;
    }
    public String getTransactionType() {
        return transactionType;
    }
    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }
    
	@Override
	public String toString() {
		return "TransactionDTO [transactionId=" + transactionId + ", transactionAmount=" + transactionAmount
				+ ", transactionDate=" + transactionDate + ", transactionTime=" + transactionTime + ", balanceAmount="
				+ balanceAmount + ", customerAccountNumber=" + customerAccountNumber + ", transactionType="
				+ transactionType + "]";
	}
    
    
}



