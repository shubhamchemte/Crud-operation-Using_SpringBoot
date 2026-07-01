package com.shubh.Dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.shubh.model.Product;

@Repository
public class ProductDaoImpl implements ProductDao 
{

	@Autowired
	JdbcTemplate jdbctemplate;


	public void insertProduct(Product product) 
	{
		String sqlquery1 = "INSERT INTO PRODUCT VALUES (?,?,?,?)";

		jdbctemplate.update(sqlquery1, product.getProductId(), product.getProductName(), product.getDescription(),
				product.getPrice());

	}

	public List<Product> getAllProducts() 
	{
		String sqlquery2 = "SELECT * FROM PRODUCT";

		    return jdbctemplate.query(sqlquery2, (rs, rowNum) ->
		    {

			Product p1 = new Product();

			p1.setProductId(rs.getInt("ProductId"));
			p1.setProductName(rs.getString("ProductName"));
			p1.setDescription(rs.getString("Description"));
			p1.setPrice(rs.getDouble("Price"));
			return p1;
		});
	}

	public void deleteProduct(int productId) 
	{
		String sqluqery3 = "DELETE FROM PRODUCT WHERE PRODUCTID=?";

		jdbctemplate.update(sqluqery3,productId);

	}

	public void updateProduct(Product product) 
	{
		String sqlquery4 = " UPDATE PRODUCT SET PRODUCTNAME=?,DESCRIPTION=?,PRICE=? WHERE PRODUCTID=?";

		jdbctemplate.update(sqlquery4, product.getProductName(), product.getDescription(), product.getPrice(),
				product.getProductId());

	}

}
