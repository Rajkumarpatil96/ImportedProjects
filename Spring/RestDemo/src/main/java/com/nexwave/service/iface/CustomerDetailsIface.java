package com.nexwave.service.iface;

import com.nexwave.dto.CustomerDetailsDto;
import com.nexwave.util.ApiResponse;

public interface CustomerDetailsIface {
	
	
	ApiResponse registerCustomer(CustomerDetailsDto customerDetailsDto);
	
	ApiResponse updateCustomer(CustomerDetailsDto customerDetailsDto);
	
	ApiResponse getCustromerDetailById(int id);
	ApiResponse deletecustomer(int id);
//	CustomerDetails updateCustomerById(int id);

}
