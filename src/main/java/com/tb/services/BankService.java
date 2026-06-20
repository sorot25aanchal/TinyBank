package com.tb.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tb.model.Accounting;

@Service
public class BankService {

	@Autowired
	BankStore bs;

	public void createAccount(int accountNo, String name, int amount) {
		Accounting ac = new Accounting(accountNo, name, amount);
		BankStore.globalMap.put(accountNo, ac);
	}

	public void deposit(int account, int amount) {
		Accounting a=BankStore.globalMap.get(account);
		a.setAmount(a.getAmount()+amount);
	}

	public int chkBal(int accNo) {
		Accounting ac = BankStore.globalMap.get(accNo);
		return ac.getAmount();
	}

}
