package com.countryservice.demo.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.countryservice.demo.beans.Product;
import com.countryservice.demo.controllers.AddResponse;

	

	
	public class Productservice {
		static HashMap<Integer,Product> productIdMap;
	
	
	{
		productIdMap=new HashMap<Integer,Product>();
		
		Product indiaProduct=new Product(1,"Fan","JGB5252", 1200, 23);
		Product ausProduct=new Product(2,"Cooler","ASD545F", 450, 780);
		Product ukProduct=new Product(3,"AC","DSFS232", 7870, 20);
		
		productIdMap.put(1, indiaProduct);
		productIdMap.put(2, ausProduct);
		productIdMap.put(3, ukProduct);
	}
	
	public List getAllProducts()
	{
		List Products=new ArrayList(productIdMap.values());
		return Products;
		
	} 
	
	public Product getProductbyID(int id)	
	{
		Product product=productIdMap.get(id);
		return product;
	}
	
	public Product getProductbyName(String productName)	
	{
		Product product=null;
		for(int i: productIdMap.keySet())
		{
				if(productIdMap.get(i).getProd_name().equals(productName))
					product=productIdMap.get(i);
		}
		return product;
	}
	
	public Product addProduct(Product product)
	{
		product.setProd_Id(getMaxId());
		productIdMap.put(product.getProd_Id(), product);
		return product;
	}
	
	//Utility Method 
	public static int getMaxId()
	{
		int max=0;
		for(int id:productIdMap.keySet())
			if(max<=id)
				max=id;
		return max+1;
	}
	
	public Product updateProduct(Product product)
	{
		if(product.getProd_Id()>0)
			productIdMap.put(product.getProd_Id(), product);
		return product;
	}
	
	public AddResponse deleteProduct(int id)
	{
		productIdMap.remove(id);
		AddResponse res=new AddResponse();
		res.setMsg("Product deleted...");
		res.setId(id);
		return res;
	}


}
