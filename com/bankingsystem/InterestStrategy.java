package com.bankingsystem;
import java.math.BigDecimal;

interface InterestStrategy {
	//Calculate interest from balance
	public BigDecimal calculateInterest(BigDecimal balance);
}
