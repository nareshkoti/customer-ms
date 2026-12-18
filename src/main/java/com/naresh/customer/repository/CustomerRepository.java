package com.naresh.customer.repository;

import com.naresh.customer.model.CustomerDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.Optional;

public interface CustomerRepository extends JpaSpecificationExecutor<CustomerDetails>, JpaRepository<CustomerDetails, Long> {

    Optional<CustomerDetails> findByName(final String name);

    Optional<CustomerDetails> findByMobileNumber(final String mobileNumber);

    Optional<CustomerDetails> findByEmailId(final String emailId);


}
