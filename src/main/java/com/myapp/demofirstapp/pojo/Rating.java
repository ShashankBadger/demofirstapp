package com.myapp.demofirstapp.pojo;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class Rating {
	private double rate;
	private int count;
}
