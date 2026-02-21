package com.borneochemical.soa.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "m02aprecondethistory")
public class M02APReconDetHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Code")
    private Long code;

    @Column(name = "Customercode", nullable = false, length = 25)
    private String customercode;
    
    @Column(name = "Result", nullable = false, length = 25)
    private String result;

    @Column(name = "Remarks", nullable = false, length = 100)
    private String remarks;

    @Column(name = "Updatedtime", nullable = false)
    private LocalDateTime updatedtime;

    @Column(name = "Updatedby", nullable = false, length = 50)
    private String updatedby;

    // Getters and setters
    public Long getCode() { return code; }
    public void setCode(Long code) { this.code = code; }
    public String getResult() { return result; }
    public void setResult(String result) { this.result = result; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
    public LocalDateTime getUpdatedtime() { return updatedtime; }
    public void setUpdatedtime(LocalDateTime updatedtime) { this.updatedtime = updatedtime; }
    public String getUpdatedby() { return updatedby; }
    public void setUpdatedby(String updatedby) { this.updatedby = updatedby; }
    public String getCustomercode() { return customercode; }
    public void setCustomercode(String customercode) { this.customercode = customercode; }
    
    @Override
    public String toString() {
        return "M02APReconDetHistory{" +
               "code=" + code +
               ", result='" + result + '\'' +
               ", remarks='" + remarks + '\'' +
               ", updatedTime=" + updatedtime +
               ", updatedBy='" + updatedby + '\'' +
               '}';
    }
}
