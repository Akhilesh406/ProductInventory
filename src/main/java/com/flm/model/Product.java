package com.flm.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.web.WebProperties.Resources.Chain.Strategy;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "products")
public class Product {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long productId;

	@Column(nullable = false, unique = true)
	private String productName;

	@Column(nullable = false)
	private long price;

	private long discount;

	@Column(nullable = false)
	private boolean isAvaliable;

	@Column(nullable = false)
	private int stock;

	private double rating;

	public Product(String productName, long price, long discount, boolean isAvaliable, int stock, double rating) {
		super();
		this.productName = productName;
		this.price = price;
		this.discount = discount;
		this.isAvaliable = isAvaliable;
		this.stock = stock;
		this.rating = rating;
	}

}
