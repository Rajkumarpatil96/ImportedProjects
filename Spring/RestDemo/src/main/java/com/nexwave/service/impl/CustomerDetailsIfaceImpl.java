
package com.nexwave.service.impl;

import java.util.Objects;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nexwave.dto.CustomerDetailsDto;
import com.nexwave.model.CustomerDetails;
import com.nexwave.repository.CustomerDetailsRepository;
import com.nexwave.service.iface.CustomerDetailsIface;
import com.nexwave.util.ApiResponse;

@Service
public class CustomerDetailsIfaceImpl implements CustomerDetailsIface {

	@Autowired
	CustomerDetailsRepository customerDetailsRepository;

	@Override
	public ApiResponse registerCustomer(CustomerDetailsDto customerDetailsDto) {
		try {

			if (customerDetailsDto != null || !Objects.nonNull(customerDetailsDto)) {
				CustomerDetails customerDetails = new CustomerDetails();
				customerDetails.setFirstName(customerDetailsDto.getFirstName());
				customerDetails.setLastName(customerDetailsDto.getLastName());
				customerDetails.setEmailId(customerDetailsDto.getEmailId());
				customerDetails.setDateOfBirth(customerDetailsDto.getDateOfBirth());
				customerDetails.setAddress(customerDetailsDto.getAddress());
				customerDetails.setMobileNo(customerDetailsDto.getMobileNo());
				customerDetailsRepository.save(customerDetails);
				return new ApiResponse("Customer Registraion Successfully", true, customerDetails);
			} else {
				return new ApiResponse("Customer Cant be null or empty", false, null);
			}
		} catch (Exception e) {
			e.printStackTrace();
			return new ApiResponse(e.getMessage(), false, null);
		}
	}

	@Override
	public ApiResponse getCustromerDetailById(int id) {
		try {

			CustomerDetails customerDetails = customerDetailsRepository.getCustomerDetailsById(id);
			if (customerDetails != null) {
				return new ApiResponse("Succssfully feached data", true, customerDetails);
			} else {
				return new ApiResponse("Data not found for this id", false, null);
			}
		} catch (Exception e) {
			e.printStackTrace();
			return new ApiResponse(e.getMessage(), false, null);
		}
	}

//	public CustomerDetails updateCustomerById(int id) {
//		CustomerDetailsDto customerDetailsDto=new CustomerDetailsDto();
//	CustomerDetails existCustomer = customerDetailsRepository.getCustomerDetailsById(id);
//	existCustomer.setFirstName(customerDetailsDto.getFirstName());
//	existCustomer.setLastName(customerDetailsDto.getLastName());
//	existCustomer.setDateOfBirth(customerDetailsDto.getMobileNo());
//	existCustomer.setAddress(customerDetailsDto.getAddress());
//	existCustomer.setEmailId(customerDetailsDto.getEmailId());
//	existCustomer.setMobileNo(customerDetailsDto.getMobileNo());
//	CustomerDetails updated_Customer = customerDetailsRepository.save(existCustomer);
//	return updated_Customer;
//		
//	}

	@Override
	public ApiResponse updateCustomer(CustomerDetailsDto customerDetailsDto) {
		try {

			if (customerDetailsDto != null) {
				CustomerDetails existCustomer = customerDetailsRepository
						.getCustomerDetailsById(customerDetailsDto.getCustomerId());
				CustomerDetails customerDetails = new CustomerDetails();
				customerDetails.setCustomerId(existCustomer.getCustomerId());
				customerDetails.setFirstName(customerDetailsDto.getFirstName());
				customerDetails.setLastName(customerDetailsDto.getLastName());
				customerDetails.setEmailId(customerDetailsDto.getEmailId());
				customerDetails.setDateOfBirth(customerDetailsDto.getDateOfBirth());
				customerDetails.setMobileNo(customerDetailsDto.getMobileNo());
				customerDetailsRepository.save(customerDetails);

				return new ApiResponse("updated Successfully", true, customerDetails);

			} else {
				return new ApiResponse("Customer does not exist", false, null);
			}
		} catch (Exception e) {
			e.printStackTrace();
			return new ApiResponse(e.getMessage(), false, null);
		}

	}

	@Override
	public ApiResponse deletecustomer(int id) {
		try {
			
			customerDetailsRepository.deleteById(id);
			return new ApiResponse("deleted Successfully", true, null);
		} catch (Exception e) {
			e.printStackTrace();
			return new ApiResponse(e.getMessage(), false, null);
		}

	}
}