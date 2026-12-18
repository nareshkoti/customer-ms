package com.naresh.customer.service.impl;

import com.naresh.customer.dto.CustomerDTO;
import com.naresh.customer.mapping.CustomerMapper;
import com.naresh.customer.model.CustomerDetails;
import com.naresh.customer.repository.CustomerRepository;
import com.naresh.customer.service.CustomerDetailsService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class CustomerDetailsServiceImpl implements CustomerDetailsService {

    private final CustomerRepository customerRepository;

    private final CustomerMapper customerMapper;

    @Transactional
    @Override
    public void save(final CustomerDTO customerDTO) {
        log.info("Saving customer details: {}", customerDTO);
        CustomerDetails customerDetails = customerRepository.save(customerMapper.convert(customerDTO));

        log.info("{} customer id saved successfully", customerDetails.getId());
    }

    @Override
    public CustomerDTO findByEmailId(String emailId) {

        log.info("{} is the emailId received:", emailId);
        return customerRepository.findByEmailId(emailId).map(customerMapper::convert).orElse(null);
    }

    @Override
    public CustomerDTO findByMobileNumber(String mobileNumber) {
        log.info("{} is the mobileNumber received:", mobileNumber);
        return customerRepository.findByMobileNumber(mobileNumber)
                .map(customerMapper::convert)
                .orElse(null);
    }

    @Override
    public CustomerDTO findByName(String name) {
        log.info("{} is the name received:", name);
        return customerRepository.findByName(name)
                .map(customerMapper::convert)
                .orElse(null);
    }

    @Transactional
    @Override
    public void updateCustomerDetails(final CustomerDTO customerDTO) {

        log.info("Updating customer details: {}", customerDTO);
        customerRepository.findByEmailId(customerDTO.emailId())
                .ifPresentOrElse(cust -> {
                    cust.setName(customerDTO.name());
                    cust.setMobileNumber(customerDTO.mobileNumber());
                    cust.setAge(customerDTO.age());
                }, () -> log.error("{} emailId not found", customerDTO.emailId()));

    }
}
