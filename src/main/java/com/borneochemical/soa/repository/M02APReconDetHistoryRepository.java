package com.borneochemical.soa.repository;

import com.borneochemical.soa.dto.HistoryData;
import com.borneochemical.soa.model.M02APReconDetHistory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface M02APReconDetHistoryRepository extends JpaRepository<M02APReconDetHistory, Long> {
	//List<M02APReconDetHistory> findByUpdatedby(String updatedby);
	
	@Query("SELECT new com.borneochemical.soa.dto.HistoryData(h.code, h.result, h.remarks, h.updatedtime, r.customername) " +
	           "FROM M02APReconDetHistory h JOIN M02APRecon r ON r.customercode = h.customercode " +
	           "WHERE h.updatedby = :updatedby")
	    List<HistoryData> findHistoryWithCustomername(@Param("updatedby") String updatedBy);
}
