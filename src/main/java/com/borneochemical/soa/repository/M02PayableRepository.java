package com.borneochemical.soa.repository;

import com.borneochemical.soa.model.M02Payable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface M02PayableRepository extends JpaRepository<M02Payable, Long> {
	List<M02Payable> findByVouchernumberAndCustcode(String voucherNumber, String custCode);
	List<M02Payable> findByCustcodeAndBalancebase(String custCode, BigDecimal balanceBase);
}
