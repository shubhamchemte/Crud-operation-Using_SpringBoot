package com.shubh.service;

import java.util.List;

import com.shubh.model.Product;

public interface ProductService 
{
	
	void addProduct(Product product);
	
	List<Product> retrieveAllProducts();
	
    void deleteProduct(int productId);
    
    void updateProduct(Product product);


}