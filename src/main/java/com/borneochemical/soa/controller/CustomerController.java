package com.borneochemical.soa.controller;


import com.borneochemical.soa.model.M02APRecon;
import com.borneochemical.soa.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;
    
    @GetMapping
    public List<M02APRecon> getCustomers() {
        return customerService.getAllCustomers();
    }
}

