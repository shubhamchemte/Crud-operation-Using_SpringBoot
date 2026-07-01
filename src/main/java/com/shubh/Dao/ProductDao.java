package com.shubh.Dao;

import java.util.List;

import com.shubh.model.Product;

public interface ProductDao 
{
	void insertProduct(Product product);
	
	List<Product> getAllProducts();
	
	void deleteProduct(int productId);
	
	void updateProduct(Product product);

}
