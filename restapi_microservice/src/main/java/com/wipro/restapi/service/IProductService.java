package com.wipro.restapi.service;

import java.util.List;

import com.wipro.restapi.dto.ProductDTO;
import com.wipro.restapi.entity.Product;

public interface IProductService {

	
	 public  Product   addProduct(ProductDTO productDTO);
	 
	 public  ProductDTO  getById(int pid);
	 
	 public List<Product>  getAllProducts();
	
	 public Product updateProduct(ProductDTO productDTO);
	
}