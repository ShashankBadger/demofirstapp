package com.myapp.demofirstapp.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.myapp.demofirstapp.pojo.ErrorResponse;
import com.myapp.demofirstapp.pojo.ProductResponse;
import com.myapp.demofirstapp.pojo.User;
import com.myapp.demofirstapp.service.interfaces.ProductService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

//import com.myapp.demofirstapp.service.interfaces.MathService;



@RestController
@RequiredArgsConstructor
@Slf4j
@RequestMapping("/api/v1/")
public class MathController {
	
	private final ProductService productService;
	
	@PostMapping("/greeting")
	public ResponseEntity<String> greeting(@RequestBody User user) {
		log.info("This  method Called user : {}", user);
		String message = "<h1>Hello, " + user.getName() + "!</h1>";
		return ResponseEntity
				.ok()
				.header("Content-Type", "text/html; charset=UTF-8")
				.body(message);
	}
	
	
	
	@GetMapping("/Msg")
	public ResponseEntity<ProductResponse> Message() {
		log.info("This  method Called");
		ProductResponse response = productService.getProduct();
		return ResponseEntity.ok(response);
	}
	
	
	
	@GetMapping("/not-supported")
	public ResponseEntity<ErrorResponse> notSupportedMethod() {
		log.info("Received GET request on /not-supported endpoint");
		ErrorResponse errorResponse = new ErrorResponse();
		errorResponse.setMessage("errorMessage");
		errorResponse.setDetails("This URL path is not supported.");
		return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST); // Return the name of the error view
	}
	
}
