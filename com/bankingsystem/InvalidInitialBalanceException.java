package com.bankingsystem;

class InvalidInitialBalanceException extends IllegalArgumentException{
	InvalidInitialBalanceException(String message){
		super(message);
	}
}
