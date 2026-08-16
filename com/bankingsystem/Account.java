package com.bankingsystem;

import java.util.ArrayList;
import java.util.List;
import java.math.BigDecimal;

//abstract class
//polymorphism
abstract class Account implements Comparable<Account>{
	
	private int accountNumber;
	protected BigDecimal balance;
	protected InterestStrategy interestStrategy;
	private final List<Movement> movements;
	
	//constructor
	Account(int accountNumber, BigDecimal balance, InterestStrategy interestStrategy){
		this.accountNumber = accountNumber;
		this.balance = balance;
		this.interestStrategy = interestStrategy;
		this.movements = new ArrayList<>();
	}
	
	//encapsulation: getter
	int getAccountNumber(){
		return this.accountNumber;
	}
	
	BigDecimal getBalance() {
		return this.balance;
	}

	void checkBalance() {
		System.out.println("Balance is: " + getBalance());
	}
	
	//applyInterest function is not an abstract class
	//all the accounts ask their strategies how much interest they should apply
	public void applyInterest() {
		this.balance = this.balance.add(
				interestStrategy.calculateInterest(this.balance)
		);
	}
	
	//implemented by subclasses
	abstract boolean deposit(BigDecimal amount);
	abstract boolean withdraw(BigDecimal amount);
	
	//Only account can add movements
	void addMovement(Movement movement) {
		movements.add(movement);
	}
	
	//encapsulation
	//return an unmodifiable list
	List<Movement> getMovements(){
		return List.copyOf(movements);
	}
	
	@Override
	//The ordering of Accounts is by balance
	//BigDecimal already implements Comparable<BigDecimal>
	//Default ordering = balance ascending (from smallest to largest value)
	public int compareTo(Account other) {
		return this.balance.compareTo(other.balance);
	}
	
	@Override
	public String toString() {
		return "Account Number #" + accountNumber +
				" | Type: " + getClass().getSimpleName() +
				" | Balance: $" + balance; 
	}
}
