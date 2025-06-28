package com.nexwave.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.nexwave.model.CustomerDetails;

@Repository
public interface CustomerDetailsRepository extends JpaRepository<CustomerDetails, Integer> {
	
	
	@Query(value = "select * from customer_datils where customer_id =? ", nativeQuery = true)
	CustomerDetails getCustomerDetailsById(int id);

}
