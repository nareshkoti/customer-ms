package com.naresh.customer.service;

import com.naresh.customer.dto.CustomerDTO;

public interface CustomerDetailsService {

    void save(CustomerDTO customerDetails);

    CustomerDTO findByEmailId(final String emailId);

    CustomerDTO findByMobileNumber(final String mobileNumber);

    CustomerDTO findByName(final String name);

    void updateCustomerDetails(CustomerDTO customerDTO);
}
