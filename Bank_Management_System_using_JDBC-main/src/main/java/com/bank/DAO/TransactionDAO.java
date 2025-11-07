package com.bank.DAO;

import java.sql.Connection;

import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

import com.bank.DTO.TransactionDTO;

public class TransactionDAO 
{
    private static final String url = "jdbc:mysql://localhost:3307/bank_management_system?user=root&password=root";

    private static final String insert_transaction = "insert into transaction_details (Transaction_Amount, Transaction_Date, Transaction_Time, Balance_Amount, Customer_Account_Number, Transaction_Type) values (?, ?, ?, ?, ?, ?)";

    private static final String select_transactions_by_account_number = "select * FROM transaction_details where Customer_Account_Number = ? ";

    //-------------------------------------------------------------------
    // Insert Transaction Method
    public void insertTransaction(TransactionDTO transactionDTO) 
    {
        try 
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(url);

            PreparedStatement preparedStatement = connection.prepareStatement(insert_transaction);

            //get the details from transactionDTO
            
            preparedStatement.setDouble(1, transactionDTO.getTransactionAmount());
            preparedStatement.setDate(2, transactionDTO.getTransactionDate());
            preparedStatement.setTime(3, transactionDTO.getTransactionTime());
            preparedStatement.setDouble(4, transactionDTO.getBalanceAmount());
            preparedStatement.setInt(5, transactionDTO.getCustomerAccountNumber());
            preparedStatement.setString(6, transactionDTO.getTransactionType());

            int result = preparedStatement.executeUpdate();

            System.out.println("Transaction Insert Result: " + result);

        } 
        catch (ClassNotFoundException e) 
        {
            e.printStackTrace();
        } 
        catch (SQLException e) 
        {
            e.printStackTrace();
        }
    }

    //------------------------------------------------------------------------------------------
    // Get transaction list by account number
    public List<TransactionDTO> getTransactionListByAccountNumber(int accountNumber) 
    {
        List<TransactionDTO> transactionList = new ArrayList<>();

        try 
        {
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection = DriverManager.getConnection(url);

            PreparedStatement preparedStatement = connection.prepareStatement(select_transactions_by_account_number);

            preparedStatement.setInt(1, accountNumber);

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) 
            {
                TransactionDTO transactionDTO = new TransactionDTO();

                transactionDTO.setTransactionId(resultSet.getInt("Transaction_Id"));
                transactionDTO.setTransactionAmount(resultSet.getDouble("Transaction_Amount"));
                transactionDTO.setTransactionDate(resultSet.getDate("Transaction_Date"));
                transactionDTO.setTransactionTime(resultSet.getTime("Transaction_Time"));
                transactionDTO.setBalanceAmount(resultSet.getDouble("Balance_Amount"));
                transactionDTO.setCustomerAccountNumber(resultSet.getInt("Customer_Account_Number"));
                transactionDTO.setTransactionType(resultSet.getString("Transaction_Type"));

                transactionList.add(transactionDTO);
               
            }

            return transactionList;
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
}




