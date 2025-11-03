package com.flm.Service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import com.flm.Service.ProductService;
import com.flm.dao.ProductRepository;
import com.flm.dto.ProductRequestDto;
import com.flm.dto.ProductResponseDto;
import com.flm.model.Product;


@Service
public class ProductServiceImpl implements ProductService {

	private final ProductRepository productRepository;

	public ProductServiceImpl(ProductRepository productRepository) {
		this.productRepository = productRepository;
	}

	@Override
	public ProductResponseDto save(ProductRequestDto productRequestDto) {

		Product product = new Product();
		product.setProductName(productRequestDto.getProductName());
		product.setPrice(productRequestDto.getPrice());
		product.setDiscount(productRequestDto.getDiscount());
		product.setStock(productRequestDto.getStock());
		if (product.getStock() > 0) {
			product.setAvaliable(true);
		}

		Product savedProduct = productRepository.save(product);

		ProductResponseDto productResponseDto = new ProductResponseDto();
		BeanUtils.copyProperties(savedProduct, productResponseDto);

		return productResponseDto;
	}

	@Override
	public List<ProductResponseDto> getProducts() {
		List<Product> products = productRepository.findAll();

		List<ProductResponseDto> productList = buildProductsResponselist(products);

		return productList;
	}

	private List<ProductResponseDto> buildProductsResponselist(List<Product> products) {
		List<ProductResponseDto> productList = new ArrayList<>();

		for (Product product : products) {
			ProductResponseDto productResponseDto = new ProductResponseDto();
			BeanUtils.copyProperties(product, productResponseDto);
			productList.add(productResponseDto);
		}
		return productList;
	}

	@Override
	public ProductResponseDto getProductById(long id) {
		Product product = productRepository.findById(id).get();
		ProductResponseDto productResponseDto = new ProductResponseDto();
		BeanUtils.copyProperties(product, productResponseDto);
		return productResponseDto;
	}

	@Override
	public List<ProductResponseDto> getProductByName(String productName) {
		List<Product> products = productRepository.findByproductNameContaining(productName);

		List<ProductResponseDto> productsResponselist = buildProductsResponselist(products);

		return productsResponselist;
	}

	@Override
	public List<ProductResponseDto> saveAllproducts(List<ProductRequestDto> productRequestDtos) {

		List<Product> products = buildProductsList(productRequestDtos);

		List<Product> savedProducts = productRepository.saveAll(products);
		List<ProductResponseDto> productsResponselist = buildProductsResponselist(savedProducts);
		return productsResponselist;
	}

	private List<Product> buildProductsList(List<ProductRequestDto> productRequestDtos) {
		List<Product> products = new ArrayList<>();
		for (ProductRequestDto productRequestDto : productRequestDtos) {
			Product product = new Product();
			BeanUtils.copyProperties(productRequestDto, product);
			product.setAvaliable(true);
			products.add(product);
		}
		return products;
	}

	@Override
	public ProductResponseDto updateProductRating(long id, double rating) {
		Optional<Product> optioalProduct = productRepository.findById(id);
		if (optioalProduct.isPresent()) {
			Product product = optioalProduct.get();
			product.setRating(rating);

			Product savedproduct = productRepository.save(product);
			ProductResponseDto productResponseDto = new ProductResponseDto();
			BeanUtils.copyProperties(savedproduct, productResponseDto);
			return productResponseDto;
		}

		return new ProductResponseDto();

	}

	@Override
	public String deleteProduct(long id) {
		Optional<Product> optionalProduct = productRepository.findById(id);
		if (optionalProduct.isPresent()) {
			Product product = optionalProduct.get();
			productRepository.delete(product);
			return product.getProductName();
		}
		return null;
	}

}
