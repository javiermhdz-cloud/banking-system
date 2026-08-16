package com.bankingsystem;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

class Main {

	public static void main(String[] args) {
		
		System.out.println("=== BANKING SYSTEM ===");
		
		//polymorphism
		System.out.println("\n--- POLYMORPHISM ---");
		
		Account savings = new SavingsAccount(1001, new BigDecimal("150000"));
		Account checking = new CheckingAccount(1002, new BigDecimal("5000"));
		Account investment = new InvestmentAccount(1003, new BigDecimal("1000000"), true);
		
		System.out.println(savings);
		System.out.println(checking);
		System.out.println(investment);
		
		//Casting (downcast)
		System.out.println("\n--- CASTING ---");
		
		if(savings instanceof SavingsAccount) {
			SavingsAccount savingsAccount = (SavingsAccount) savings;
			System.out.println("Balance before withdrawal: " + savingsAccount);
			
			savingsAccount.withdraw((new BigDecimal("10000")));
			System.out.println("Balance after withdrawal: " + savingsAccount);
		}
		
		//Strategy pattern applyInterest()
		System.out.println("\n--- STRATEGY PATTERN ---");
		
		savings.applyInterest();
		investment.applyInterest();
		checking.applyInterest();
		
		System.out.println("After applying interest:");
		
		System.out.println(savings);
		System.out.println(checking);
		System.out.println(investment);
		
		//Comparable
		List<Account> accounts = new ArrayList<>();
		
		accounts.add(savings);
		accounts.add(checking);
		accounts.add(investment);
		
		//passing null means natural ordering
		System.out.println("\n--- COMPARABLE ---");
		
		accounts.sort(null);
		
		System.out.println("Sorted by balance ASCENDING order: ");
		for(Account account : accounts) {
			System.out.println(account);
		}
		
		//Lambda Comparator
		System.out.println("\n--- COMPARATOR + LAMBDA ---");
		accounts.sort(AccountComparators.balanceDescendingComparator);
		
		System.out.println("Sorted by balance DESCENDING order: ");
		for(Account account : accounts) {
			System.out.println(account);
		}
		
		//Anonymous Comparator
		System.out.println("\n--- COMPARATOR + ANONYMOUS CLASS ---");
		accounts.sort(AccountComparators.accountNumberComparator);
		
		System.out.println("Sorted by account number ASCENDING order: ");
		for(Account account : accounts) {
			System.out.println(account);
		}
		
		//Singleton
		System.out.println("\n--- SINGLETON ---");
		
		Bank bank1 = Bank.getInstance();
		Bank bank2 = Bank.getInstance();
		System.out.println("bank1 == bank2: " + (bank1 == bank2));
		System.out.println("Bank instances created: " + Bank.counter);
		
		//Client
		System.out.println("\n--- CLIENT ---");
		
		Client client = new Client(1, "John Doe", 1800444, "Los Angeles", savings);
		
		System.out.println("Client ID: " + client.getId());
		System.out.println("Client Name: " + client.getName());
		System.out.println("Client Phone: " + client.getPhoneNumber());
		System.out.println("Client Address: " + client.getAddress());
		
		System.out.println("\nClient Accounts:");
		for(Account account: client.getAccounts()) {
			System.out.println(account);
		}
		
		System.out.println("\n=== END ===");
	}

}
