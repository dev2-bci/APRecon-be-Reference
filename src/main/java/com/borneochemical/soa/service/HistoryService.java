package com.borneochemical.soa.service;


import com.borneochemical.soa.dto.HistoryData;
import com.borneochemical.soa.model.M02APReconDetHistory;
import com.borneochemical.soa.repository.M02APReconDetHistoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class HistoryService {

    @Autowired
    private M02APReconDetHistoryRepository historyRepository;

    public void recordComparison(String customerCode, String result, String remarks, String updatedBy) {
        M02APReconDetHistory history = new M02APReconDetHistory();
        history.setCustomercode(customerCode);
        history.setResult(result);
        history.setRemarks(remarks);
        history.setUpdatedtime(LocalDateTime.now());
        history.setUpdatedby(updatedBy);
        historyRepository.save(history);
    }
    
//    public List<M02APReconDetHistory> getHistoryByUpdatedby(String updatedBy) {
//        return historyRepository.findByUpdatedby(updatedBy);
//    }
    
    public List<HistoryData> getHistoryByUpdatedby(String updatedBy) {
        return historyRepository.findHistoryWithCustomername(updatedBy);
    }
}
