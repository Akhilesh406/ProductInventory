package com.flm.Service;


import java.util.List;

import com.flm.dto.ProductRequestDto;
import com.flm.dto.ProductResponseDto;

public interface ProductService {

	public ProductResponseDto save(ProductRequestDto productRequestDto);

	public  List<ProductResponseDto> getProducts();

	public ProductResponseDto getProductById(long id);

	public List<ProductResponseDto>  getProductByName(String productName);

	public List<ProductResponseDto> saveAllproducts(List<ProductRequestDto> productRequestDto);

	public ProductResponseDto updateProductRating(long id, double rating);

	public String deleteProduct(long id);
	


	
}
