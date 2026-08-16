package com.bankingsystem;

import java.math.BigDecimal;

class SavingsInterest implements InterestStrategy{
	@Override
	public BigDecimal calculateInterest(BigDecimal balance) {
		return balance.multiply(new BigDecimal("0.03"));
	}
}
