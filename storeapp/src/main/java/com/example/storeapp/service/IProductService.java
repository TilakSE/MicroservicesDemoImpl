package com.example.storeapp.service;

import java.util.List;

import com.example.storeapp.domain.Product;

public interface IProductService {
	
	public Product addProduct(Product product);
	public Product updateProduct(Product product);
	public List<Product> getAllProducts();
	public Product getProductById(Long id);
	public void deleteProductById(Long id);
	
	public List<Product> findByName(String name);
	public List<Product> findByBrand(String brand);
	public List<Product> findByPrice(double price);
}
	