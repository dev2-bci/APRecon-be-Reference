package com.borneochemical.soa.service;

import com.borneochemical.soa.dto.InvoiceData;
import com.borneochemical.soa.model.M02Payable;
import com.borneochemical.soa.repository.M02PayableRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class PayableService {

    @Autowired
    private M02PayableRepository payableRepository;

    /**
     * Retrieve records from m02Payable where CustCode equals the given customerCode and BalanceBase = 0,
     * then filter out any whose voucherNumber is already present in the inserted invoice list.
     * For those not present, return an InvoiceData with remark "SOA missing".
     */
    public List<InvoiceData> getPayableInvoices(String customerCode, List<InvoiceData> insertedInvoices) {
        // Get invoice numbers (voucher numbers) from inserted invoices.
        Set<String> insertedVoucherNumbers = insertedInvoices.stream()
                .map(InvoiceData::getInvoiceno)
                .collect(Collectors.toSet());

        // Query m02Payable where CustCode equals customerCode and BalanceBase equals 0.
        List<M02Payable> payables = payableRepository.findByCustcodeAndBalancebase(customerCode, BigDecimal.ZERO);

        // For each payable record not in insertedInvoices, create an InvoiceData record.
        return payables.stream()
                .filter(p -> !insertedVoucherNumbers.contains(p.getVouchernumber()))
                .map(p -> {
                    InvoiceData inv = new InvoiceData();
                    // Mark type as "Payable" (or choose a label that makes sense).
                    inv.setType("Payable");
                    inv.setInvoiceno(p.getVouchernumber());
                    inv.setInvoicedate("Not specified");
                    inv.setInvoiceamt("Not specified");
                    inv.setInvoiceduedate("Not specified");
                    inv.setPonumber("Not specified");
                    inv.setIspaid("Not specified");
                    inv.setIsexist("Not specified");
                    inv.setRemarks("SOA missing");
                    inv.setRefcode("Not specified");
                    return inv;
                })
                .collect(Collectors.toList());
    }
}
