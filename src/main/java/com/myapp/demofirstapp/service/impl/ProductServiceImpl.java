package com.myapp.demofirstapp.service.impl;

import java.util.Arrays;

import org.springframework.stereotype.Service;

import com.myapp.demofirstapp.pojo.ProductResponse;
import com.myapp.demofirstapp.pojo.Rating;
import com.myapp.demofirstapp.service.interfaces.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

	@Override
	public ProductResponse getProduct() {
		Rating rating = Rating.builder()
				.rate(4.5)
				.count(100)
				.build();
		
		ProductResponse productResponse = ProductResponse.builder()
				.id("e43638ce-6aa0-4b85-b27f-e1d07eb678c6")
				.image("images/products/athletic-cotton-socks-6-pairs.jpg")
				.name("Black and Gray Athletic Cotton Socks - 6 Pairs")
				.rating(rating)
				.priceCents(1090)
				.keywords(Arrays.asList("socks", "sports", "apparel"))
				.build();
		return productResponse;
	}

}
