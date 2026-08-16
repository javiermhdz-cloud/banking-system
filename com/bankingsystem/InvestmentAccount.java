package com.bankingsystem;
import java.math.BigDecimal;

class InvestmentAccount extends Account{
	private static final BigDecimal REQUIRED_BALANCE = new BigDecimal(1000000); //one million
	private boolean matured;
	
	InvestmentAccount(int accountNumber, BigDecimal initialBalance, boolean matured){
		super(accountNumber, validateBalance(initialBalance), new InvestmentInterest());
		this.matured = matured;
	}
	
	private static BigDecimal validateBalance(BigDecimal initialBalance) {
		if(initialBalance.compareTo(REQUIRED_BALANCE) < 0) {
			throw new InvalidInitialBalanceException(
					"Investment account required a balance of $:" + REQUIRED_BALANCE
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
		if(amount.compareTo(this.balance) <= 0  && matured &&
				amount.compareTo(BigDecimal.ZERO) > 0) {
			this.balance = this.balance.subtract(amount);
			return true;
		}
		return false;
	}
	
}
