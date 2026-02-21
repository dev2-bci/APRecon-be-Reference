package com.borneochemical.soa.repository;

import com.borneochemical.soa.model.M02APReconDet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//public interface M02APReconDetRepository extends JpaRepository<M02APReconDet, Long> {
//    Optional<M02APReconDet> findByInvoiceno(String invoiceno);
//}

@Repository
public interface M02APReconDetRepository extends JpaRepository<M02APReconDet, Long> {
	List<M02APReconDet> findByInvoiceno(String invoiceno);
}