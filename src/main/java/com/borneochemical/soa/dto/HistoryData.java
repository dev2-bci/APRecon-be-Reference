package com.borneochemical.soa.dto;

import java.time.LocalDateTime;

public class HistoryData {
    private Long code;
    private String result;
    private String remarks;
    private LocalDateTime updatedTime;
    private String customerName; // Instead of updatedBy

    public HistoryData(Long code, String result, String remarks, LocalDateTime updatedTime, String customerName) {
        this.code = code;
        this.result = result;
        this.remarks = remarks;
        this.updatedTime = updatedTime;
        this.customerName = customerName;
    }

    // Getters and setters
    public Long getCode() {
        return code;
    }
    public void setCode(Long code) {
        this.code = code;
    }
    public String getResult() {
        return result;
    }
    public void setResult(String result) {
        this.result = result;
    }
    public String getRemarks() {
        return remarks;
    }
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
    public LocalDateTime getUpdatedTime() {
        return updatedTime;
    }
    public void setUpdatedTime(LocalDateTime updatedTime) {
        this.updatedTime = updatedTime;
    }
    public String getCustomerName() {
        return customerName;
    }
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }
    
    @Override
    public String toString() {
        return "HistoryData{" +
               "code=" + code +
               ", result='" + result + '\'' +
               ", remarks='" + remarks + '\'' +
               ", updatedTime=" + updatedTime +
               ", customerName='" + customerName + '\'' +
               '}';
    }
}
