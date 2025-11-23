package com.myapp.demofirstapp.pojo;

import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ProductResponse {
	private String id;
    private String image;
    private String name;
    private Rating rating;
    private int priceCents;
    private List<String> keywords;
}
