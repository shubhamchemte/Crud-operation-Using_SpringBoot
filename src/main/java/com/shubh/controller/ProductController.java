package com.shubh.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import com.shubh.model.Product;
import com.shubh.service.ProductService;

@Controller
public class ProductController 
{
	@Autowired
	ProductService service;
	
	public void addProduct(Product product)
	{
		service.addProduct(product);
	}
	
	public List<Product> retrieveAllProducts()
	{
		return service.retrieveAllProducts();
	}
	
	public void deleteProduct(int ProductId)
	{
		service.deleteProduct(ProductId);
	}
	
	public void updateProduct(Product product)
	{
		service.updateProduct(product);
	}

}
