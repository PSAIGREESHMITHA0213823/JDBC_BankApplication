package com.jdbc.bank;

public class BankModel {
	private long accountId;
	private String accountHolder;
	private double balance;
	//Creating Constructor
	public BankModel(long accountId, String accountHolder, double balance) {
		super();
		this.accountId = accountId;
		this.accountHolder = accountHolder;
		this.balance = balance;
	}
	public BankModel()
	{
		
	}
	
	public long getAccountId() {
		return accountId;
	}
	public void setAccountId(long accountId) {
		this.accountId = accountId;
	}
	public String getAccountHolder() {
		return accountHolder;
	}
	public void setAccountHolder(String accountHolder) {
		this.accountHolder = accountHolder;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}

}
