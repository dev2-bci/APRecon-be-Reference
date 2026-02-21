package com.borneochemical.soa.model;

import jakarta.persistence.*;
import java.time.LocalDate;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "\"m02APRecon\"")
public class M02APRecon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Code")
    private Long code;

    @Column(name = "Custcontacttype", nullable = false, length = 10)
    private String custcontacttype;

    @Column(name = "Customercode", nullable = false, length = 25)
    private String customercode;

    @Column(name = "Customername", nullable = false, length = 100)
    private String customername;

    @Column(name = "Transdate", nullable = false)
    private LocalDateTime transdate;

    @Column(name = "Asat", nullable = false)
    private LocalDateTime asat;

    @Column(name = "Remarks", nullable = false, length = 2000)
    private String remarks;

    // Getters and Setters

    public Long getCode() {
        return code;
    }
    public void setCode(Long code) {
        this.code = code;
    }
    public String getCustcontacttype() {
        return custcontacttype;
    }
    public void setCustcontacttype(String custcontacttype) {
        this.custcontacttype = custcontacttype;
    }
    public String getCustomercode() {
        return customercode;
    }
    public void setCustomercode(String customercode) {
        this.customercode = customercode;
    }
    public String getCustomername() {
        return customername;
    }
    public void setCustomername(String customername) {
        this.customername = customername;
    }
    public LocalDateTime getTransdate() {
        return transdate;
    }
    public void setTransdate(LocalDateTime transdate) {
        this.transdate = transdate;
    }
    public LocalDateTime getAsat() {
        return asat;
    }
    public void setAsat(LocalDateTime asat) {
        this.asat = asat;
    }
    public String getRemarks() {
        return remarks;
    }
    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
