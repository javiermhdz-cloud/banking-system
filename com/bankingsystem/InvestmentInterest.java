package com.bankingsystem;
import java.math.BigDecimal;

class InvestmentInterest implements InterestStrategy{
	@Override
	public BigDecimal calculateInterest(BigDecimal balance) {
		return balance.multiply(new BigDecimal("0.08"));
	}
}
