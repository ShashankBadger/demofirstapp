package com.myapp.demofirstapp.pojo;

import lombok.Data;

@Data
public class ErrorResponse {
	private String message;
	private String details;
}
