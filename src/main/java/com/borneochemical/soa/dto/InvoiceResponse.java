package com.borneochemical.soa.dto;


import java.util.List;

public class InvoiceResponse {
    private String message;
    private String invoiceData; // JSON string if needed
    private List<InvoiceData> finalList; // The final comparison result
    private List<InvoiceData> payableList;
    
    public InvoiceResponse() {}

    public InvoiceResponse(String message) {
        this.message = message;
    }

    public InvoiceResponse(String message, String invoiceData) {
        this.message = message;
        this.invoiceData = invoiceData;
    }

    public InvoiceResponse(String message, List<InvoiceData> finalList, List<InvoiceData> payableList) {
        this.message = message;
        this.finalList = finalList;
        this.payableList = payableList;
    }

    // Getters and setters...
    public String getMessage() {
        return message;
    }
    public void setMessage(String message) {
        this.message = message;
    }
    public String getInvoiceData() {
        return invoiceData;
    }
    public void setInvoiceData(String invoiceData) {
        this.invoiceData = invoiceData;
    }
    public List<InvoiceData> getFinalList() {
        return finalList;
    }
    public void setFinalList(List<InvoiceData> finalList) {
        this.finalList = finalList;
    }
    
    public List<InvoiceData> getPayableList() {
        return payableList;
    }
    public void setPayableList(List<InvoiceData> payableList) {
        this.payableList = payableList;
    }
}


