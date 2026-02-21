package com.borneochemical.soa.service;

import com.borneochemical.soa.dto.InvoiceData;
import com.borneochemical.soa.dto.InvoiceResponse;
import com.borneochemical.soa.model.M02APReconDet;
import com.borneochemical.soa.repository.M02APReconDetRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
public class InvoiceInsertionService {

    @Autowired
    private M02APReconDetRepository reconDetRepository;

    // Define two possible formatters.
    private final DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("dd MMM yy", java.util.Locale.ENGLISH);
    private final DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("dd/MM/yyyy", java.util.Locale.ENGLISH);

    private LocalDate parseDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty() || "Not specified".equalsIgnoreCase(dateStr)) {
            return null;
        }
        try {
            return LocalDate.parse(dateStr, formatter1);
        } catch (Exception e) {
            try {
                return LocalDate.parse(dateStr, formatter2);
            } catch (Exception ex) {
                return null;
            }
        }
    }

    /**
     * Inserts or updates invoice data records.
     * If duplicates exist and force is false, returns an InvoiceResponse with the cached invoice data JSON.
     * @param invoiceDataList the list of invoice records.
     * @param force if true, update duplicate records; if false, do not update duplicates.
     * @return an InvoiceResponse indicating the result.
     */
    public InvoiceResponse insertInvoiceData(List<InvoiceData> invoiceDataList, boolean force) {
        List<String> duplicateInvoices = new ArrayList<>();
        for (InvoiceData data : invoiceDataList) {
            List<M02APReconDet> existingRecords = reconDetRepository.findByInvoiceno(data.getInvoiceno());
            M02APReconDet entity;
            if (!existingRecords.isEmpty()) {
                if (!force) {
                    duplicateInvoices.add(data.getInvoiceno());
                    // Skip processing this record if not forcing.
                    continue;
                } else {
                    entity = existingRecords.get(0);
                }
            } else {
                entity = new M02APReconDet();
            }

            entity.setType(data.getType());
            entity.setInvoiceno(data.getInvoiceno());

            LocalDate ld = parseDate(data.getInvoicedate());
            entity.setInvoicedate(ld != null ? ld.atStartOfDay() : null);

            try {
                if (!"Not specified".equalsIgnoreCase(data.getInvoiceamt())) {
                    entity.setInvoiceamt(new BigDecimal(data.getInvoiceamt()));
                } else {
                    entity.setInvoiceamt(BigDecimal.ZERO);
                }
            } catch (Exception e) {
                entity.setInvoiceamt(BigDecimal.ZERO);
            }

            LocalDate dueDate = parseDate(data.getInvoiceduedate());
            entity.setInvoiceduedate(dueDate != null ? dueDate.atStartOfDay() : null);

            entity.setPonumber(data.getPonumber());

            String isPaid = data.getIspaid();
            if (isPaid == null || isPaid.trim().isEmpty() || "Not specified".equalsIgnoreCase(isPaid)) {
                entity.setIspaid("N");
            } else {
                entity.setIspaid(isPaid.trim().substring(0, 1));
            }

            String isExist = data.getIsexist();
            if (isExist == null || isExist.trim().isEmpty() || "Not specified".equalsIgnoreCase(isExist)) {
                entity.setIsexist("N");
            } else {
                entity.setIsexist(isExist.trim().substring(0, 1));
            }

            entity.setRemarks("Not specified".equalsIgnoreCase(data.getRemarks()) ? "" : data.getRemarks());

            try {
                if (!"Not specified".equalsIgnoreCase(data.getRefcode())) {
                    entity.setRefcode(Long.parseLong(data.getRefcode()));
                } else {
                    entity.setRefcode(0L);
                }
            } catch (Exception e) {
                entity.setRefcode(0L);
            }

            reconDetRepository.save(entity);
        }

        // If duplicates exist and not forcing, return a structured response.
        if (!duplicateInvoices.isEmpty() && !force) {
            try {
                ObjectMapper mapper = new ObjectMapper();
                String invoiceDataJson = mapper.writeValueAsString(invoiceDataList);
                String message = "The following invoice numbers already exist: " + duplicateInvoices +
                                 ". Do you want to insert/update them anyway?";
                System.out.println("invoiceDataJson"+invoiceDataJson);
                return new InvoiceResponse(message, invoiceDataJson);
            } catch (Exception e) {
                String message = "The following invoice numbers already exist: " + duplicateInvoices +
                                 ". Do you want to insert/update them anyway? (Failed to cache invoice data)";
                return new InvoiceResponse(message);
            }
        }
        return new InvoiceResponse("Invoice data processed and inserted/updated.");
    }
}
