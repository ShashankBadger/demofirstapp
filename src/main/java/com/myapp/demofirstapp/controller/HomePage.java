package com.myapp.demofirstapp.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
public class HomePage {
	@GetMapping
	public String getMethod() {
		log.info("Received request for index page");
		return "index";
	}
	
	@PostMapping("/add")
	public String addMethod(@RequestParam int num1, @RequestParam int num2, Model model) {
		log.info("Received request to add numbers: {} and {}", num1, num2);
		model.addAttribute("result", num1 + num2);
		return "index";
	}
	
	@PostMapping("/subtract")
	public String subtractMethod(@RequestParam int num1, @RequestParam int num2, Model model) {
		log.info("Received request to add numbers: {} and {}", num1, num2);
		model.addAttribute("result", num1 - num2);
		return "index";
	}
	
	@PostMapping("/multiply")
	public String multiplyMethod(@RequestParam int num1, @RequestParam int num2, Model model) {
		log.info("Received request to add numbers: {} and {}", num1, num2);
		model.addAttribute("result", num1 * num2);
		return "index";
	}
	
	@PostMapping("/divide")
	public String divideMethod(@RequestParam int num1, @RequestParam int num2, Model model) {
		log.info("Received request to add numbers: {} and {}", num1, num2);
		model.addAttribute("result", num1 / num2);
		return "index";
	}
}
