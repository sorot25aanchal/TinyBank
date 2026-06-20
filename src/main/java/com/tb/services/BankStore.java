package com.tb.services;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Component;

import com.tb.model.Accounting;

@Component
public class BankStore {

	public static Map<Integer, Accounting> globalMap=new ConcurrentHashMap<>();

}
