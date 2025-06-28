package com.countryservice.demo.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.countryservice.demo.beans.Product;
import com.countryservice.demo.services.Productservice;




@RestController
public class ProductController {

	//@Autowired(required=true)
	Productservice productService= new Productservice();
	
	@GetMapping("/getProducts")
	public List getCountries()
	{
		return productService.getAllProducts();
	}
	
	@GetMapping("/getProducts/{id}")
	public Product getProductById(@PathVariable(value="id") int id)
	{
		return productService.getProductbyID(id);
	}
	
	@GetMapping("/getProducts/productname")
	public Product getProductByName(@RequestParam(value="name") String productName)
	{
		return productService.getProductbyName(productName);
	}
	
	@PostMapping("/addProduct")
	public Product addProduct(@RequestBody Product product)
	{
		return productService.addProduct(product);
	}
	
	@PutMapping("/updateProduct")
	public Product updateProduct(@RequestBody Product product)
	{
		return productService.updateProduct(product);
	}
	
	@DeleteMapping("/deleteProduct/{id}")
	public AddResponse deleteProduct(@PathVariable(value="id") int id)
	{
		return productService.deleteProduct(id);
	}
}
