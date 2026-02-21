package com.borneochemical.soa.service;

import com.borneochemical.soa.dto.InvoiceData;
import com.borneochemical.soa.model.M02Payable;
import com.borneochemical.soa.repository.M02PayableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InvoiceComparisonService {

    @Autowired
    private M02PayableRepository payableRepository;

    /**
     * For each invoice in invoiceDataList, check if there's a matching record in m02Payable
     * where voucherNumber = invoiceNo AND custCode = the given customerCode.
     * If found, set remarks = "nothing".
     * If not found, set remarks = "SOA missing".
     * Return a new list with updated remarks.
     */
    public List<InvoiceData> compareWithPayable(List<InvoiceData> invoiceDataList, String customerCode) {
        List<InvoiceData> updatedList = new ArrayList<>();
        
        for (InvoiceData invoice : invoiceDataList) {
            // If the insertion logic might already set remarks, we can preserve or override it here.
            // We'll override for demonstration:
            List<M02Payable> payables = payableRepository.findByVouchernumberAndCustcode(invoice.getInvoiceno(), customerCode);
            if (!payables.isEmpty()) {
                invoice.setRemarks("No Missing."); 
            } else {
                invoice.setRemarks("Payable missing.");
            }
            updatedList.add(invoice);
        }
        return updatedList;
    }
}
