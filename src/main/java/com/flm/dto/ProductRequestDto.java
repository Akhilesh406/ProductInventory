package com.flm.dto;

import lombok.Data;

@Data
public class ProductRequestDto {

	private String productName;

	private long price;

	private long discount;

	private int stock;
}
