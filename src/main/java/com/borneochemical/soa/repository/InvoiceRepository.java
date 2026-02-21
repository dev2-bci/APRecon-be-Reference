package com.borneochemical.soa.repository;

import com.borneochemical.soa.model.Invoice;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
    // Add custom query methods if needed, e.g.,
    Invoice findByInvoiceNumber(String invoiceNumber);
}
