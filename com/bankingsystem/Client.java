package com.bankingsystem;
import java.util.List;
import java.util.ArrayList;


//Access Modifier: default
class Client {
	
	private int id;
	private String name;
	private int phoneNumber;
	private String address;
	private List<Account> accounts = new ArrayList<>();
	
	//default
	Client(int id, String name, int phoneNumber, String address, Account account){
		this.id = id;
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.address = address;
		this.accounts.add(account);
	}
	
	//encapsulation: getters
	int getId(){
		return this.id;
	}
	
	String getName() {
		return this.name;
	}
	
	int getPhoneNumber() {
		return this.phoneNumber;
	}
	
	String getAddress() {
		return this.address;
	}
	
	List<Account> getAccounts() {
		return List.copyOf(this.accounts);
	}
	
	//setters
	//encapsulation
	//Do not modify client id and client name,
	//to avoid people stealing money.
	void setPhoneNumber(int phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	
	void setAddress(String address) {
		this.address = address;
	}
}
