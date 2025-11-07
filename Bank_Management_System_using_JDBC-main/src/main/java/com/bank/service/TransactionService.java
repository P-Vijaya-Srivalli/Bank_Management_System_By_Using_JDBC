package com.bank.service;

import java.sql.Date;
import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Scanner;

import com.bank.DAO.CustomerDAO;
import com.bank.DAO.TransactionDAO;
import com.bank.DTO.CustomerDetailsDTO;
import com.bank.DTO.TransactionDTO;

public class TransactionService 
{

    Scanner scanner = new Scanner(System.in);
    
    CustomerDAO customerDAO = new CustomerDAO();
    
    TransactionDAO transactionDAO = new TransactionDAO();

    // Method to perform credit operation
    public void TransactionAmount(TransactionDTO transactionDTO) 
    {
        TransactionDTO transactionDTO2 = new TransactionDTO();
        
        transactionDTO2.setCustomerAccountNumber(transactionDTO.getCustomerAccountNumber());
        transactionDTO2.setBalanceAmount(transactionDTO.getBalanceAmount());
        transactionDTO2.setTransactionAmount(transactionDTO.getTransactionAmount());
        transactionDTO2.setTransactionDate(transactionDTO.getTransactionDate());
        transactionDTO2.setTransactionTime(transactionDTO.getTransactionTime());
        transactionDTO2.setTransactionType(transactionDTO.getTransactionType());
    
        transactionDAO.insertTransaction(transactionDTO2);
    }
//--------------------------------------------------------------------------------------------------------------
}