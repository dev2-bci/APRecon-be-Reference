package com.borneochemical.soa.repository;

import com.borneochemical.soa.model.M02APRecon;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface M02APReconRepository extends JpaRepository<M02APRecon, Long> {
   // Optional<M02APRecon> findByCustomerCode(String customerCode);
}
