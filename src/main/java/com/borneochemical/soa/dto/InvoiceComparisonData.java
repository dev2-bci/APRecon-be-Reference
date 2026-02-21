package com.borneochemical.soa.dto;

import com.borneochemical.soa.model.M02APRecon;
import com.borneochemical.soa.model.M02APReconDet;
import com.borneochemical.soa.model.M02Payable;

public class InvoiceComparisonData {
    private M02Payable payable;
    private M02APReconDet reconDet;
    private M02APRecon recon;
    
    // Getters and Setters
    public M02Payable getPayable() {
        return payable;
    }
    public void setPayable(M02Payable payable) {
        this.payable = payable;
    }
    public M02APReconDet getReconDet() {
        return reconDet;
    }
    public void setReconDet(M02APReconDet reconDet) {
        this.reconDet = reconDet;
    }
    public M02APRecon getRecon() {
        return recon;
    }
    public void setRecon(M02APRecon recon) {
        this.recon = recon;
    }
}
