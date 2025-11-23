package com.myapp.demofirstapp.service.impl;

import org.springframework.stereotype.Component;

import com.myapp.demofirstapp.service.interfaces.MathService;


@Component
public class MathServiceImpl implements MathService {

	@Override
	public int add(int num1, int num2) {
		int sum = num1 + num2;
		return sum;
	}

}
