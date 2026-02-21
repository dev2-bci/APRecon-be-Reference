package com.borneochemical.soa.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "m02Payable")
public class M02Payable {

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Code")
    private Long code;
	private BigDecimal balancebase;
    
    private String vouchernumber;
    private String custcode;
	public Long getCode() {
		return code;
	}
	public void setCode(Long code) {
		this.code = code;
	}
	public String getVouchernumber() {
		return vouchernumber;
	}
	public void setVouchernumber(String vouchernumber) {
		this.vouchernumber = vouchernumber;
	}
	public String getCustcode() {
		return custcode;
	}
	public void setCustcode(String custcode) {
		this.custcode = custcode;
	}
	public BigDecimal getBalancebase() {
		return balancebase;
	}
	public void setBalancebase(BigDecimal balancebase) {
		this.balancebase = balancebase;
	}
}

