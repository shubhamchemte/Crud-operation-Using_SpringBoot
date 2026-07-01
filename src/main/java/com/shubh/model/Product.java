package com.shubh.model;

public class Product 
{
	int ProductId;
	String ProductName;
	String Description;
	double price;
	
	public int getProductId() 
	{
		return ProductId;
	}
	public void setProductId(int productId)
	{
		ProductId = productId;
	}
	public String getProductName() 
	{
		return ProductName;
	}
	public void setProductName(String productName)
	{
		ProductName = productName;
	}
	public String getDescription()
	{
		return Description;
	}
	public void setDescription(String description)
	{
		Description = description;
	}
	public double getPrice() 
	{
		return price;
	}
	public void setPrice(double price)
	{
		this.price = price;
	}

}
