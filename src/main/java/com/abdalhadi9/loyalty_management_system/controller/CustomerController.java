package com.abdalhadi9.loyalty_management_system.controller;

import com.abdalhadi9.loyalty_management_system.dto.CustomerRequest;
import com.abdalhadi9.loyalty_management_system.entity.Customer;
import com.abdalhadi9.loyalty_management_system.service.CustomerService;
import jakarta.persistence.Id;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity<Customer> register(@RequestBody @Valid CustomerRequest request) {
        Customer Saved = customerService.registerCustomer(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(Saved);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomer(@PathVariable Long id){
        Customer customer=customerService.getCustomerById(id);

        return ResponseEntity.ok(customer);
    }
}


