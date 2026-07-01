package com.shubh.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.shubh.Dao.ProductDao;
import com.shubh.model.Product;

@Service
public class ProductServiceImpl implements ProductService
{
	
	@Autowired
	ProductDao dao;
	
	
	@Override
	public void addProduct(Product product)
	{
		dao.insertProduct(product);
		
	}

	@Override
	public List<Product> retrieveAllProducts() 
	{
		return dao.getAllProducts();
	}

	@Override
	public void deleteProduct(int productId) 
	{
		dao.deleteProduct(productId);
	
		
	}

	@Override
	public void updateProduct(Product product) {
      dao.updateProduct(product);
		
	}

}
