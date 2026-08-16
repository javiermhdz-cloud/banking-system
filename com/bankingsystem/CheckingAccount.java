package com.bankingsystem;
import java.math.BigDecimal;

class CheckingAccount extends Account{
	private static final BigDecimal OVERDRAFT_LIMIT = new BigDecimal(-500);
	private static final BigDecimal WITHDRAW_FEE = new BigDecimal(10);
	private static final BigDecimal REQUIRED_BALANCE = new BigDecimal(0);
	
	CheckingAccount(int accountNumber, BigDecimal initialBalance){
		super(accountNumber, validateBalance(initialBalance), new NoInterest());
	}
	
	private static BigDecimal validateBalance(BigDecimal initialBalance) {
		if(initialBalance.compareTo(REQUIRED_BALANCE) < 0) {
			throw new InvalidInitialBalanceException(
					"Checking account required a balance of $:" + REQUIRED_BALANCE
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
		BigDecimal totalWithdrawAmount = amount.add(WITHDRAW_FEE);
		if(amount.compareTo(BigDecimal.ZERO) > 0 &&
				(this.balance.subtract(totalWithdrawAmount)).compareTo(OVERDRAFT_LIMIT) >= 0) {
			this.balance = this.balance.subtract(totalWithdrawAmount);
			return true;
		}
		return false;
	}
		
}
