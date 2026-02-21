package com.borneochemical.soa.controller;

import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.borneochemical.soa.dto.InvoiceComparisonData;
import com.borneochemical.soa.dto.InvoiceData;
import com.borneochemical.soa.dto.InvoiceResponse;
import com.borneochemical.soa.dto.LoginRequest;
import com.borneochemical.soa.dto.LoginResponse;
import com.borneochemical.soa.service.HistoryService;
import com.borneochemical.soa.service.InvoiceComparisonService;
import com.borneochemical.soa.service.InvoiceInsertionService;
import com.borneochemical.soa.service.InvoiceService;
import com.borneochemical.soa.service.InvoiceService2;
import com.borneochemical.soa.service.PayableService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

@RestController
@RequestMapping("/api/invoice")
public class InvoiceController {

	 @Autowired
	    private InvoiceService invoiceService;
	 private InvoiceService2 invoiceService2;
	 
	  @Autowired
	    private InvoiceInsertionService insertionService;
	  
	  @Autowired
	    private InvoiceComparisonService comparisonService;
	  
	  @Autowired
	    private PayableService payableService; 
	  
	  @Autowired
	    private HistoryService historyService; // Records comparison history
	  
	 @GetMapping("/test")
	    public String test() {
	        return "Hello, CORS is configured!";
	    }
	
 
//	    @GetMapping("/compare")
//	    public InvoiceComparisonData compareInvoice(
//	            @RequestParam String custCode,
//	            @RequestParam String voucherNumber) {
//	        return invoiceService.compareInvoice(custCode, voucherNumber);
//	    }
	    
	    @PostMapping("/login")
	    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request) {
	        // Example: Hard-coded credentials check (replace with real logic)
	    	System.out.println("request.getUsername() "+request.getUsername());
	    	System.out.println("request.getPassword() "+request.getPassword());
	    	
	        if ("john".equals(request.getUsername()) && "abc123".equals(request.getPassword())) {
	            // Success response
	            return ResponseEntity.ok(new LoginResponse("success", "Login successful!"));
	        } else {
	            // Fail response
	            return ResponseEntity
	                    .status(HttpStatus.UNAUTHORIZED)
	                    .body(new LoginResponse("error", "Invalid credentials."));
	        }
	    }
	    
	    @PostMapping("/upload")
	    public ResponseEntity<InvoiceResponse> uploadInvoice(
	            @RequestParam("file") MultipartFile file,
	            @RequestParam("customerCode") String customerCode,
	            @RequestParam(value = "force", required = false, defaultValue = "false") boolean force,
	            @RequestParam(value = "invoiceData", required = false) String invoiceDataJson) {

	        if (file.isEmpty()) {
	            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                                 .body(new InvoiceResponse("No file uploaded."));
	        }

	        System.out.println("Customer Code received: " + customerCode);

	        List<InvoiceData> invoiceDataList;
	        ObjectMapper mapper = new ObjectMapper();

	        if (force && invoiceDataJson != null && !invoiceDataJson.isEmpty()) {
	            try {
	                invoiceDataList = mapper.readValue(invoiceDataJson, new TypeReference<List<InvoiceData>>() {});
	            } catch(Exception e) {
	                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                        .body(new InvoiceResponse("Invalid invoiceData JSON provided."));
	            }
	        } else {
	            String extractedText = invoiceService.extractTextFromPdf(file);
	            invoiceDataList = invoiceService.massageInvoiceText(extractedText);
	        }

	        // Debug
	        invoiceDataList.forEach(System.out::println);

	        // Insert or update
	        InvoiceResponse insertResponse = insertionService.insertInvoiceData(invoiceDataList, force);

	        // If duplicates exist and force is false, just return the insertResponse
	        // because the user hasn't chosen to proceed with insertion yet.
	        if (insertResponse.getMessage().contains("already exist") && !force) {
	            return ResponseEntity.ok(insertResponse);
	        }

	        // Otherwise, insertion is done.
	        // Group 1: Compare with m02PayReconDet to see which invoices are missing in m02Payable.
	        List<InvoiceData> finalList = comparisonService.compareWithPayable(invoiceDataList, customerCode);

	        // Group 2: Retrieve invoices from m02Payable with CustCode = customerCode and BalanceBase = 0
	        // that are not present in m02APReconDet.
	        List<InvoiceData> payableList = payableService.getPayableInvoices(customerCode, invoiceDataList);

	        // Create a final response containing both groups.
	        InvoiceResponse finalResponse = new InvoiceResponse(insertResponse.getMessage(), finalList, payableList);
	        // Debug
	        payableList.forEach(System.out::println);
	        
	        
	        StringBuilder historyRemarks = new StringBuilder();
	        String historyResult = "OK";

	        if (!finalList.isEmpty()) {
	            int countFinal = finalList.size();
	            // Join all invoice numbers from the comparison group.
	            String finalInvoices = finalList.stream()
	                                            .map(InvoiceData::getInvoiceno)
	                                            .collect(Collectors.joining(", "));
	            historyRemarks.append(countFinal)
	                          .append(countFinal > 1 ? " invoices" : " invoice")
	                          .append(" - Invoice #")
	                          .append(finalInvoices)
	                          .append(" not found in payable table (comparisonResults). ");
	            historyResult = "NG";
	        }

	        if (!payableList.isEmpty()) {
	            int countPayable = payableList.size();
	            // Join all invoice numbers from the payable group.
	            String payableInvoices = payableList.stream()
	                                                .map(InvoiceData::getInvoiceno)
	                                                .collect(Collectors.joining(", "));
	            historyRemarks.append(countPayable)
	                          .append(countPayable > 1 ? " invoices" : " invoice")
	                          .append(" - Invoice #")
	                          .append(payableInvoices)
	                          .append(" not found in m02APReconDet (payableList). ");
	            historyResult = "NG";
	        }
	        

	        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
	        String updatedBy = auth.getName();
	        System.out.println("username "+updatedBy);
	        // Record the comparison history.
	        historyService.recordComparison(customerCode, historyResult, historyRemarks.toString(), updatedBy);

	        
	        
	        return ResponseEntity.ok(finalResponse);
	    }


}
