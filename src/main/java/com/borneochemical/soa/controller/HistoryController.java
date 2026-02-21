package com.borneochemical.soa.controller;

import com.borneochemical.soa.dto.HistoryData;
import com.borneochemical.soa.model.M02APReconDetHistory;
import com.borneochemical.soa.service.HistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/invoice/history")
public class HistoryController {

    @Autowired
    private HistoryService historyService;

    @GetMapping
    public ResponseEntity<List<HistoryData>> getHistoryByUser() {
    	 System.out.println("username ");
    	  Authentication auth = SecurityContextHolder.getContext().getAuthentication();
	        String updatedBy = auth.getName();
	        System.out.println("usernamea "+updatedBy);
//    	List<M02APReconDetHistory> historyList = historyService.getHistoryByUpdatedby(updatedBy);
//    	historyList.forEach(System.out::println);
//        return ResponseEntity.ok(historyList);
        
        List<HistoryData> historyList = historyService.getHistoryByUpdatedby(updatedBy);
        historyList.forEach(System.out::println);
        return ResponseEntity.ok(historyList);
    }
}

