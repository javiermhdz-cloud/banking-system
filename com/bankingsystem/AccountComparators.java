package com.bankingsystem;

import java.util.Comparator;

class AccountComparators {

	/*
	 * I used static keyword to make the comparator belonging to the class itself,
	 * instead of using it in an object. That way, I avoid creating a new
	 * object when I want to use it.
	 * 
	 * Furthermore, I am using the final keyword, so the user cannot replace
	 * the sorting rule: i.e. AccountComparators.BALANCE_DESCENDING = anotherComparator;
	 * 
	 * The goal is to craete reusable predefined sorting rules
	 */
	
	//Comparator using lambda
	//This comparator sorts accounts by balance
	//in descending order (largest to smallest value)
	static final Comparator<Account> balanceDescendingComparator = 
			(account1, account2) -> account2.getBalance().compareTo(account1.getBalance());
			
	//Comparator using anonymous class
	//This comparator sorts accounts by account number
	//in ascending order (from smallest to largest value)
	static final Comparator<Account> accountNumberComparator =
			new Comparator<Account>() {
		
				//I am overriding the compare() method that is declared
				//in the Comparator<T> interface.
				@Override
				public int compare(Account account1, Account account2) {
					return Integer.compare(
							account1.getAccountNumber(),
							account2.getAccountNumber()
					);
				}
			};
}
