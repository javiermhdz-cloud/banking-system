package com.bankingsystem;

import java.math.BigDecimal;
import java.time.LocalDateTime;

//final keyword in class means no other class
//can extend from Movement. Thus, it is non-inheritable.
final class Movement {
	private final MovementType type;
	private final BigDecimal amount;
	private final LocalDateTime dateTime;
	private final String description;
	
	//Constructor
	Movement(MovementType type, BigDecimal amount,
			LocalDateTime dateTime, String description){
		this.type = type;
		this.amount = amount;
		this.dateTime = dateTime;
		this.description = description;
	}
	
	MovementType getType(){
		return this.type;
	}
	
	BigDecimal getAmount(){
		return this.amount;
	}
	
	LocalDateTime getDateTime() {
		return this.dateTime;
	}
	
	String getDescription() {
		return this.description;
	}
}