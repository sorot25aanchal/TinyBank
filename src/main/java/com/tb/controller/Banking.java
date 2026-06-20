package com.tb.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tb.services.BankService;
import com.tb.services.BankStore;

@RestController
@RequestMapping("/tb")

public class Banking {

	@Autowired
	BankService bs;

	@GetMapping("/create")
	public void createAccount(@RequestParam int accountNo, @RequestParam String name, @RequestParam int amount) {
		bs.createAccount(accountNo, name, amount);
	}

	@GetMapping("/deposit")
	public void deposit(@RequestParam int accountNo, @RequestParam int amount) {
		if (BankStore.globalMap.containsKey(accountNo)) {
			bs.deposit(accountNo,amount);
		}
	}

	@GetMapping("/checkBalance")
	public int chkBal(@RequestParam int accountNo) {
		return bs.chkBal(accountNo);
	}

}
