package com.bank.service;

import java.sql.Date;

import java.sql.Time;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

import com.bank.DAO.CustomerDAO;
import com.bank.DAO.TransactionDAO;
import com.bank.DTO.CustomerDetailsDTO;
import com.bank.DTO.TransactionDTO;
import com.bank.exception.CustomerDataValidationException;

public class CustomerService // validation layer
{
	Scanner scanner = new Scanner(System.in);

	CustomerDAO customerDAO = new CustomerDAO();

	TransactionService transactionService = new TransactionService();

	CustomerDetailsDTO customerDetailsDTO;

	TransactionDAO transactionDAO=new TransactionDAO();

	// -----------------------------------------------------------------------------------------------------------------
	// For sleep Method
	public void forSleep(String value) {
		for (int i = 0; i < value.length(); i++) {
			System.out.print(value.charAt(i));
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		System.out.println();
	}
	// ------------------------------------------------------------------------------------------------------------------

	// Customer Registration Method
	public void customerRegistration() 
	{
		System.out.println("Enter customer name");
		String name = scanner.next();

		System.out.println("Enter customer mobile number");
		long mobilenumber = scanner.nextLong();

		System.out.println("Enter customer emailid");
		String emailid = scanner.next();

		System.out.println("Enter customer aadharnumber");
		long aadharnumber = scanner.nextLong();

		System.out.println("Enter customer pannumber");
		String pannumber = scanner.next();

		System.out.println("Enter customer gender");
		String gender = scanner.next();

		System.out.println("Enter customer address");
		String address = scanner.next();

		System.out.println("Enter customer dateofbirth");
		String dateofbirth = scanner.next();

		System.out.println("enter the amount");
		double amount = scanner.nextDouble();

		// -------------------------------------------------------------------
		// mobile number validation

		boolean mobilestatus = true;
		while (mobilestatus) {
			try {
				if (mobilenumber >= 6000000000l && mobilenumber <= 9999999999l) {
					if (customerDAO.getCustomerDetailsByUsingMobileNumber(mobilenumber)) {
						throw new CustomerDataValidationException("Already mobile number exists");
					} else {
						mobilestatus = false;
					}
				} else {
					throw new CustomerDataValidationException("Invalid mobile number");
				}
			} catch (CustomerDataValidationException e) {

				System.out.println(e.getExceptionmsg());

				System.out.println("Please enter mobile number again:");
				mobilenumber = scanner.nextLong(); // read new value
			}

		}

		// -------------------------------------------------------------------------
		// email id validation
		boolean emailidstatus = true;
		while (emailidstatus) {

			try {
				if (emailid.endsWith("@gmail.com")) {
					if (customerDAO.getCustomerDetailsByUsingEmailid(emailid)) {
						throw new CustomerDataValidationException("Email id already exists");
					} else {
						emailidstatus = false;
					}
				} else {
					throw new CustomerDataValidationException("Invalid email id");
				}
			} catch (CustomerDataValidationException e) {
				System.out.println(e.getExceptionmsg());

				System.out.println("Enter customer emailid");
				emailid = scanner.next(); // read new value
			}

			// -------------------------------------------------------------------------
			// aadhar number validation

			long tempAadhar = aadharnumber;
			int aadharnumbercount = 0;
			while (tempAadhar > 0) {
				aadharnumbercount++;
				tempAadhar /= 10;
			}
			if (aadharnumbercount != 12) {
				throw new CustomerDataValidationException("Invalid aadhar number");
			}

			// -------------------------------------------------------------------------
			// pan number validation

			if (pannumber.length() == 10) {
				// Check first 5 characters are alphabets
				for (int i = 0; i < 5; i++) {
					if (Character.isAlphabetic(pannumber.charAt(i))) {

					}
				}
				// Check last 5 characters are digits
				for (int i = 5; i < 10; i++) {
					if (Character.isDigit(pannumber.charAt(i))) {

					}
				}
			} else {
				throw new CustomerDataValidationException("Invalid pan number");
			}

			// -------------------------------------------------------------------------
			// gender validation

			if (!(gender.equalsIgnoreCase("Male") || gender.equalsIgnoreCase("Female"))) {
				throw new CustomerDataValidationException("Invalid Gender");
			}

			// -------------------------------------------------------------------------
			// initilization of values
			CustomerDetailsDTO customerDetailsDTO = new CustomerDetailsDTO(name, mobilenumber, aadharnumber, emailid,
					address, gender, pannumber, Date.valueOf(dateofbirth), amount, 0, 0);

			customerDAO.insertCustomerDetails(customerDetailsDTO);
		}

	}

	// ------------------------------------------------------------------------------------------------------

	// Customer Login Method
	public void customerLogin() {

		System.out.println("Enter customer emailid");
		String emailid = scanner.next();

		System.out.println("Enter customer pin");
		int pin = scanner.nextInt();

		customerDetailsDTO = customerDAO.selectCustomerDetailsByUsingEmailIdAndPin(emailid, pin);

		if (customerDetailsDTO != null) {
			// Based on the gender we have to get Hello mr/miss name
			if (customerDetailsDTO.getGender().equalsIgnoreCase("Male")) {
				System.out.println("Hello Mr." + customerDetailsDTO.getCustomername());
				customerOperations();
			}
			if (customerDetailsDTO.getGender().equalsIgnoreCase("Female")) {
				System.out.println("Hello Miss." + customerDetailsDTO.getCustomername());
				customerOperations();
			}
		} else {
			System.out.println("Invalid Emailid And Pin");
		}

	}

	// ----------------------------------------------------------------------------------------------------------
	public void customerOperations() {
		System.out.println(
				"Enter " + "\n 1.To Credit" + "\n 2.To Debit" + "\n 3.To Check Balance" + "\n 4.To Get Statement"
						+ "\n 5.To Change Pin" + "\n 6.To Update Details" + "\n 7.To Send Account Closing request");
		int choice = scanner.nextInt();

		switch (choice) {
		case 1:
			System.out.println("Credit");
			customerCreditOperation();
		
			break;

		case 2:
			System.out.println("Debit");
			customerDebitOperation();
		
			break;

		case 3:
			System.out.println("Check Balance");
			customerCheckBalanceOperation();
			break;

		case 4:
			System.out.println("Get Statement");
			customerGetStatementOperation();
			break;

		case 5:
			System.out.println("Change Pin");
			customerChangePinOperation();
			break;

		case 6:
			System.out.println("Update Details");
			customerUpdateDetailsOperation();
			break;

		case 7:
			System.out.println("Send Account Closing Request");
			customerSendAccountClosingRequest();
			break;

		default:
			System.out.println("Invalid choice entered");
			break;
		}
	}

	// --------------------------------------------------------------------------------------------------------------------
	// Customer Operations methods

	// debit Method
	private void customerDebitOperation() {
		System.out.println("Enter Account Number");
		int accountnumber = scanner.nextInt();

		CustomerDetailsDTO deatilsDTO = customerDAO.getCustomerDetailsByUsingAccountNumber(accountnumber);

		if (deatilsDTO != null && accountnumber == customerDetailsDTO.getAccountnumber()) {

			System.out.println("Enter Amount");
			double useramount = scanner.nextDouble();

			if (useramount >= 0) {
				double databaseamount = deatilsDTO.getAmount();

				if (databaseamount >= useramount) {
					double balanceamount = databaseamount - useramount;

					boolean updated = customerDAO.updateAmountByUsingAccountNumber(accountnumber, balanceamount);
					if (updated) {
						
						TransactionDTO transactionDTO = new TransactionDTO();
						
						transactionDTO.setBalanceAmount(balanceamount);
						transactionDTO.setCustomerAccountNumber(accountnumber);
						transactionDTO.setTransactionAmount(useramount);
						transactionDTO.setTransactionType("DEBIT");
						transactionDTO.setTransactionDate(Date.valueOf(LocalDate.now()));
						transactionDTO.setTransactionTime(Time.valueOf(LocalTime.now()));
						System.out.println("Debited successfully. New balance: " + balanceamount);
						transactionService.TransactionAmount(transactionDTO);

					} else {
						System.out.println("Failed to update balance.");
					}
				} else {
					System.out.println("Insufficient Balance");
				}
			} else {
				System.out.println("Invalid amount");
			}
		} else {
			System.out.println("Invalid Account Number");
		}
	}

	// --------------------------------------------------------

	// Credit Method (Add amount)
	private void customerCreditOperation() {
		System.out.println("Enter Account Number");
		int accountnumber = scanner.nextInt();

		CustomerDetailsDTO detailsDTO = customerDAO.getCustomerDetailsByUsingAccountNumber(accountnumber);

		if (detailsDTO != null && accountnumber == customerDetailsDTO.getAccountnumber()) {
			System.out.println("Enter Amount to Credit");
			double useramount = scanner.nextDouble();

			if (useramount > 0) {
				double databaseamount = detailsDTO.getAmount();
				double balanceamount = databaseamount + useramount;

				boolean updated = customerDAO.updateAmountByUsingAccountNumber(accountnumber, balanceamount);
				if (updated) 
				{
					TransactionDTO transactionDTO = new TransactionDTO();
					transactionDTO.setBalanceAmount(balanceamount);
					transactionDTO.setCustomerAccountNumber(accountnumber);
					transactionDTO.setTransactionAmount(useramount);
					transactionDTO.setTransactionType("CREDIT");
					transactionDTO.setTransactionDate(Date.valueOf(LocalDate.now()));
					transactionDTO.setTransactionTime(Time.valueOf(LocalTime.now()));
					System.out.println("Credited successfully. New balance: " + balanceamount);
					transactionService.TransactionAmount(transactionDTO);
				} else {
					System.out.println("Failed to update balance.");
				}
			} else {
				System.out.println("Invalid amount");
			}
		} else {
			System.out.println("Invalid Account Number");
		}
	}

	// --------------------------------------------------------
	// Check Balance Method
	private void customerCheckBalanceOperation() {
		System.out.println("Enter Account Number");
		int accountnumber = scanner.nextInt();

		CustomerDetailsDTO detailsDTO = customerDAO.getCustomerDetailsByUsingAccountNumber(accountnumber);

		if (detailsDTO != null && accountnumber == customerDetailsDTO.getAccountnumber()) {
			System.out.println("Your current balance is: " + detailsDTO.getAmount());
		} else {
			System.out.println("Invalid Account Number");
		}
	}

	// --------------------------------------------------------
	// Get Statement Method
	private void customerGetStatementOperation() {
		System.out.println("Enter Account Number");
		int accountnumber = scanner.nextInt();

		if (accountnumber == customerDetailsDTO.getAccountnumber()) {
			List<TransactionDTO> transactions = transactionDAO.getTransactionListByAccountNumber(accountnumber);

			if (transactions.isEmpty()) {
				System.out.println("No transactions found.");
			}

			else {
				System.out.println("Transaction Statement:");
				System.out.println("ID | Amount | Date | Time | Balance After | Type");
				for (TransactionDTO transaction : transactions) {
					System.out.println(transaction.getTransactionId() + " | " + transaction.getTransactionAmount()
							+ " | " + transaction.getTransactionDate() + " | " + transaction.getTransactionTime()
							+ " | " + transaction.getBalanceAmount() + " | " + transaction.getTransactionType());
				}

			}
		} 
		else
		{
			System.out.println("Invalid Account Number");
		}
	}

	// --------------------------------------------------------
	// Change Pin Method
	private void customerChangePinOperation() {
		System.out.println("Enter Account Number");
		int accountnumber = scanner.nextInt();

		if (accountnumber == customerDetailsDTO.getAccountnumber()) {
			System.out.println("Enter Old PIN");
			int oldPin = scanner.nextInt();

			if (oldPin == customerDetailsDTO.getPin()) {
				System.out.println("Enter New PIN");
				int newPin = scanner.nextInt();

				boolean updated = customerDAO.updatePinByAccountNumber(accountnumber, newPin);

				if (updated)
				{
					System.out.println("PIN changed successfully.");
					customerDetailsDTO.setPin(newPin);
				} else {
					System.out.println("Failed to update PIN.");
				}
			} else {
				System.out.println("Old PIN incorrect.");
			}
		} else {
			System.out.println("Invalid Account Number");
		}
	}

	// --------------------------------------------------------
	// Update Details Method
	// based on account number update address and email
	private void customerUpdateDetailsOperation() 
	{
		System.out.println("Enter Account Number");
		int accountnumber = scanner.nextInt();

		if (accountnumber == customerDetailsDTO.getAccountnumber())
		{
			System.out.println("Enter new address:");
			scanner.nextLine();
			String newAddress = scanner.nextLine();

			System.out.println("Enter new email:");
			String newEmail = scanner.nextLine();

			boolean updated = customerDAO.updateCustomerDetailsByAccountNumber(accountnumber, newAddress, newEmail);

			if (updated)
			{
				System.out.println("Details updated successfully.");

				customerDetailsDTO.setAddress(newAddress);
				customerDetailsDTO.setEmailid(newEmail);
			} 
			else 
			{
				System.out.println("Failed to update details.");
			}
		}

		else {
			System.out.println("Invalid Account Number");
		}
	}

	// --------------------------------------------------------
	// Send Account Closing Request Method
	private void customerSendAccountClosingRequest() 
	{
		System.out.println("Enter Account Number");
		int accountnumber = scanner.nextInt();

		if (accountnumber == customerDetailsDTO.getAccountnumber())
		{
			boolean requestSent = customerDAO.sendAccountClosingRequest(accountnumber);

			if (requestSent) 
			{
				System.out.println("Account closing request sent successfully.");
			} 
			else
			{
				System.out.println("Failed to send account closing request.");
			}

		}

		else {
			System.out.println("Invalid Account Number");
		}

	}
	// ------------------------------------------------------------
}
