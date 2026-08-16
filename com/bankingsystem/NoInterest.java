package com.bankingsystem;

import java.math.BigDecimal;

class NoInterest implements InterestStrategy{
	@Override
	public BigDecimal calculateInterest(BigDecimal balance) {
		return BigDecimal.ZERO;
	}
}
