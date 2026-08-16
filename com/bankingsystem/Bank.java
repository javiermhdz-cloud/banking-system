package com.bankingsystem;

//Singleton
//Access Modifier: default
class Bank {
	
	static int counter;
	//encapsulation
	private static Bank bank;

	private Bank() {
		counter++;
	}
	
	//encapsulation
	static Bank getInstance() {
		if(bank == null) {
			bank = new Bank();
			return bank;
		}
		else {
			return bank;
		}
	}
	
}
