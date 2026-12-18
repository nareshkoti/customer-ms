package com.naresh.customer.controller;

import com.naresh.customer.dto.CustomerDTO;
import com.naresh.customer.service.CustomerDetailsService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customer/v1")
@Slf4j
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerDetailsService customerDetailsService;

    @PostMapping
    @ResponseStatus(code = HttpStatus.CREATED)
    public void saveCustomer(@RequestBody final CustomerDTO customerDTO) {
        log.info("Saving customer details for {}", customerDTO);
        customerDetailsService.save(customerDTO);
    }

    @GetMapping("/byName")
    public ResponseEntity<CustomerDTO> getCustomerByName(@RequestParam(name="name") final String name){

        log.info("{} is the name received.", name);
        return ResponseEntity.ok(customerDetailsService.findByName(name));

    }

    @GetMapping("/byEmailId")
    public ResponseEntity<CustomerDTO> getCustomerByEmailId(@RequestParam(name="emailId") final String emailId){

        log.info("{} is the emailId received.", emailId);
        return ResponseEntity.ok(customerDetailsService.findByEmailId(emailId));

    }

    @GetMapping("/byMobileNumber")
    public ResponseEntity<CustomerDTO> getCustomerByMobileNumber(@RequestParam(name="mobileNumber") final String mobileNumber){

        log.info("{} is the mobileNumber received.", mobileNumber);
        return ResponseEntity.ok(customerDetailsService.findByMobileNumber(mobileNumber));

    }

    @PutMapping
    @ResponseStatus(code = HttpStatus.NO_CONTENT)
    public void updateCustomer(@RequestBody final CustomerDTO customerDTO) {
        log.info("The received customer details for {}", customerDTO);
        customerDetailsService.updateCustomerDetails(customerDTO);
    }

}
