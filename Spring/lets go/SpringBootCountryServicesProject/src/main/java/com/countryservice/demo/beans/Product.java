package com.countryservice.demo.beans;

public class Product {

	private int Prod_Id;
	private String Prod_name;
	private String Prod_BCODE;
	private int Prod_price;
	private int Prod_qty;
	
	public Product(int prod_Id, String prod_name, String prod_BCODE, int prod_price, int prod_qty) {
		super();
		Prod_Id = prod_Id;
		Prod_name = prod_name;
		Prod_BCODE = prod_BCODE;
		Prod_price = prod_price;
		Prod_qty = prod_qty;
	}
	public int getProd_Id() {
		return Prod_Id;
	}
	public void setProd_Id(int prod_Id) {
		Prod_Id = prod_Id;
	}
	public String getProd_name() {
		return Prod_name;
	}
	public void setProd_name(String prod_name) {
		Prod_name = prod_name;
	}
	public String getProd_BCODE() {
		return Prod_BCODE;
	}
	public void setProd_BCODE(String prod_BCODE) {
		Prod_BCODE = prod_BCODE;
	}
	public int getProd_price() {
		return Prod_price;
	}
	public void setProd_price(int prod_price) {
		Prod_price = prod_price;
	}
	public int getProd_qty() {
		return Prod_qty;
	}
	public void setProd_qty(int prod_qty) {
		Prod_qty = prod_qty;
	}

	
	

}
