package com.borneochemical.soa.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "\"invoice\"")
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String invoiceNumber;
    private Double amount;
    // Additional fields like date, vendor info etc.
	public String getInvoiceNumber() {
		// TODO Auto-generated method stub
		return invoiceNumber;
	}

    // Getters and Setters
    // (If using Lombok, add @Data annotation to generate these automatically)
}

