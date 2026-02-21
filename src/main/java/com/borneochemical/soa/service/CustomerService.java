package com.borneochemical.soa.service;

import com.borneochemical.soa.model.M02APRecon;
import com.borneochemical.soa.repository.M02APReconRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    @Autowired
    private M02APReconRepository reconRepository;

    public List<M02APRecon> getAllCustomers() {
        return reconRepository.findAll();
    }
}