package com.borneochemical.soa.dto;

public class InvoiceData {
    private String invoiceno;
    private String invoicedate;
    private String invoiceamt;
    private String invoiceduedate;
    private String ponumber;
    private String ispaid;
    private String isexist;
    private String remarks;
    private String refcode;
    private String type;
    
    
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getInvoiceno() {
		return invoiceno;
	}
	public void setInvoiceno(String invoiceno) {
		this.invoiceno = invoiceno;
	}
	public String getInvoicedate() {
		return invoicedate;
	}
	public void setInvoicedate(String invoicedate) {
		this.invoicedate = invoicedate;
	}
	public String getInvoiceamt() {
		return invoiceamt;
	}
	public void setInvoiceamt(String invoiceamt) {
		this.invoiceamt = invoiceamt;
	}
	public String getInvoiceduedate() {
		return invoiceduedate;
	}
	public void setInvoiceduedate(String invoiceduedate) {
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
	public String getRefcode() {
		return refcode;
	}
	public void setRefcode(String refcode) {
		this.refcode = refcode;
	}

    // Getters and Setters

	 @Override
	    public String toString() {
	        return "InvoiceData{" +
	               "type='" + type + '\'' +
	               ", invoiceNo='" + invoiceno + '\'' +
	               ", invoiceDate='" + invoicedate + '\'' +
	               ", invoiceAmt='" + invoiceamt + '\'' +
	               ", invoiceDueDate='" + invoiceduedate + '\'' +
	               ", poNumber='" + ponumber + '\'' +
	               ", isPaid='" + ispaid + '\'' +
	               ", isExist='" + isexist + '\'' +
	               ", remarks='" + remarks + '\'' +
	               ", refCode='" + refcode + '\'' +
	               '}';
	    }
}

