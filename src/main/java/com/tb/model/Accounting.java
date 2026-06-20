package com.tb.model;

import org.springframework.stereotype.Component;

import lombok.Data;

@Data

public class Accounting {

	int accountNo;
	String name;
	int amount;
	
	public Accounting(int accountNo, String name, int amount) {
		super();
		this.accountNo = accountNo;
		this.name = name;
		this.amount = amount;
	}
	
	
}
