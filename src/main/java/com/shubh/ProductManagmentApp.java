package com.shubh;

import java.util.List;
import java.util.Scanner;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.ComponentScan;

import com.shubh.controller.ProductController;
import com.shubh.model.Product;

@SpringBootApplication
public class ProductManagmentApp 
{

	public static void main(String[] args) 
	{

		ApplicationContext ctx = SpringApplication.run(ProductManagmentApp.class, args);

		ProductController controller = ctx.getBean(ProductController.class);

		Scanner sc = new Scanner(System.in);

		while (true) 
		{

			System.out.println("\n====================================");
			System.out.println("      PRODUCT MANAGEMENT SYSTEM     ");
			System.out.println("====================================");
			System.out.println("1. Insert Product");
			System.out.println("2. Show All Products");
			System.out.println("3. Delete Product");
			System.out.println("4. Update Product");
			System.out.println("5. Exit");
			System.out.println("====================================");
			System.out.print("Enter your choice: ");

			int choice = sc.nextInt();

			switch (choice) {

			case 1:

				Product p = new Product();

				System.out.println("\n------ Insert Product ------");

				System.out.print("Enter Product ID: ");
				p.setProductId(sc.nextInt());

				System.out.print("Enter Product Name: ");
				p.setProductName(sc.next());

				System.out.print("Enter Description: ");
				p.setDescription(sc.next());

				System.out.print("Enter Price: ");
				p.setPrice(sc.nextDouble());

				controller.addProduct(p);

				System.out.println("✔ Product Added Successfully!");
				break;

			case 2:

				System.out.println("\n------ Product List ------");

				List<Product> list = controller.retrieveAllProducts();

				System.out.println("ID   Name   Description   Price");
				System.out.println("------------------------------------");

				for (Product product : list) {

					System.out.println(product.getProductId() + "   "
							+ product.getProductName() + "   "
							+ product.getDescription() + "   "
							+ product.getPrice());
				}

				break;

			case 3:

				System.out.println("\n------ Delete Product ------");

				System.out.print("Enter Product ID to delete: ");
				int id = sc.nextInt();

				controller.deleteProduct(id);

				System.out.println("✔ Product Deleted Successfully!");
				break;

			case 4:

				Product p3 = new Product();

				System.out.println("\n------ Update Product ------");

				System.out.print("Enter Product ID: ");
				p3.setProductId(sc.nextInt());

				System.out.print("Enter Product Name: ");
				p3.setProductName(sc.next());

				System.out.print("Enter Description: ");
				p3.setDescription(sc.next());

				System.out.print("Enter Price: ");
				p3.setPrice(sc.nextDouble());

				controller.updateProduct(p3);

				System.out.println("✔ Product Updated Successfully!");
				break;

			case 5:

				System.out.println("\nThank you for using Product Management System");
				System.exit(0);

			default:

				System.out.println("⚠ Invalid Choice! Please try again.");
				sc.close();
			}
		}
		
	}

}