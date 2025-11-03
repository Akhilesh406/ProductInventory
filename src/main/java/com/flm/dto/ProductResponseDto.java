package com.flm.dto;

import lombok.Data;

@Data
public class ProductResponseDto {

	private long productId;

	private String productName;

	private long price;

	private long discount;

	private double rating;

	private boolean isAvaliable;

	private int stock;
}
