package com.bankingsystem;

import java.math.BigDecimal;

class SavingsAccount extends Account{
	private static final BigDecimal REQUIRED_BALANCE = new BigDecimal(100000); //one hundred thousand
	private int withdrawalsThisMonth;
	
	SavingsAccount(int accountNumber, BigDecimal initialBalance){
		super(accountNumber, validateBalance(initialBalance), new SavingsInterest());
		this.withdrawalsThisMonth = 0;

	}

	private static BigDecimal validateBalance(BigDecimal initialBalance) {
		if(initialBalance.compareTo(REQUIRED_BALANCE) < 0) {
			throw new InvalidInitialBalanceException(
					"Savings account required a balance of $:" + REQUIRED_BALANCE
			);
		}
		return initialBalance;
	}
	
	@Override
	boolean deposit(BigDecimal amount) {
		if(amount.compareTo(BigDecimal.ZERO) > 0) {
			this.balance = this.balance.add(amount);
			return true;
		}
		return false;
		
	}
	
	@Override
	boolean withdraw(BigDecimal amount) {
		if(amount.compareTo(this.balance) <= 0 && this.withdrawalsThisMonth < 3 &&
				amount.compareTo(BigDecimal.ZERO) > 0 ) {
			this.balance = this.balance.subtract(amount);
			this.withdrawalsThisMonth++;
			return true;
		}
		
		return false;
	}
	
}
