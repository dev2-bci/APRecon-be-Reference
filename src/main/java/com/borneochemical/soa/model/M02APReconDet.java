package com.borneochemical.soa.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "m02APReconDet")
public class M02APReconDet {
    
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Code")
    private Long code;
	private String type;
    private String invoiceno;
    private BigDecimal invoiceamt;
    private LocalDateTime invoicedate;
    private LocalDateTime invoiceduedate;
    private String ponumber;
    private String ispaid;
    private String isexist;
    private String remarks;
    private long refcode;
    
    
    
	public long getRefcode() {
		return refcode;
	}
	public void setRefcode(long refcode) {
		this.refcode = refcode;
	}
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public Long getCode() {
		return code;
	}
	public void setCode(Long code) {
		this.code = code;
	}
	public String getInvoiceno() {
		return invoiceno;
	}
	public void setInvoiceno(String invoiceno) {
		this.invoiceno = invoiceno;
	}
	public BigDecimal getInvoiceamt() {
		return invoiceamt;
	}
	public void setInvoiceamt(BigDecimal invoiceamt) {
		this.invoiceamt = invoiceamt;
	}
	public LocalDateTime getInvoicedate() {
		return invoicedate;
	}
	public void setInvoicedate(LocalDateTime invoicedate) {
		this.invoicedate = invoicedate;
	}
	public LocalDateTime getInvoiceduedate() {
		return invoiceduedate;
	}
	public void setInvoiceduedate(LocalDateTime invoiceduedate) {
		this.invoiceduedate = invoiceduedate;
	}
	public String getPonumber() {
		return ponumber;
	}
	public void setPonumber(String ponumber) {
		this.ponumber = ponumber;
	}
	public String getIspaid() {
		return ispaid;
	}
	public void setIspaid(String ispaid) {
		this.ispaid = ispaid;
	}
	public String getIsexist() {
		return isexist;
	}
	public void setIsexist(String isexist) {
		this.isexist = isexist;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

    
    
 
    
}
