package com.borneochemical.soa.service;

import com.borneochemical.soa.dto.InvoiceComparisonData;
import com.borneochemical.soa.dto.InvoiceData;
import com.borneochemical.soa.model.M02APRecon;
import com.borneochemical.soa.model.M02APReconDet;
import com.borneochemical.soa.model.M02Payable;
import com.borneochemical.soa.repository.M02APReconDetRepository;
import com.borneochemical.soa.repository.M02APReconRepository;
import com.borneochemical.soa.repository.M02PayableRepository;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class InvoiceService {

	@Value("${openai.api.key}")
    private String openaiApiKey;
	
    @Autowired
    private M02PayableRepository payableRepository;
    
    @Autowired
    private M02APReconDetRepository reconDetRepository;
    
    @Autowired
    private M02APReconRepository reconRepository;
    
    public String extractTextFromPdf(MultipartFile file) {
   	 try (PDDocument document = PDDocument.load(file.getInputStream())) {
            PDFTextStripper stripper = new PDFTextStripper();
            System.out.println("Extracted text: "+stripper.getText(document));
//            List<InvoiceData> invoiceDataList = massageInvoiceText(stripper.getText(document));
//            invoiceDataList.forEach(System.out::println);


            
            return stripper.getText(document);
        } catch (IOException e) {
            e.printStackTrace();
            return "Error extracting text";
        }
       // PDF extraction logic (as shown above)
   }
    
    /**
     * Retrieve and combine invoice data for comparison.
     *
     * @param custCode The customer code entered on the front end.
     * @param voucherNumber The invoice number read from the uploaded PDF.
     * @return InvoiceComparisonData containing the records from m02Payable, m02APReconDet, and m02APRecon.
     */
//    public InvoiceComparisonData compareInvoice(String custCode, String voucherNumber) {
//        // Retrieve payable record by customer code and voucher number
////        Optional<M02Payable> payableOpt = payableRepository.findByCustcodeAndVouchernumber(custCode, voucherNumber);
////        if (!payableOpt.isPresent()) {
////            throw new RuntimeException("Payable record not found for customer code " + custCode + " and voucher number " + voucherNumber);
////        }
////        M02Payable payable = payableOpt.get();
////        
////        // Retrieve invoice details from m02APReconDet using invoiceNo (assumed to match voucherNumber)
////        Optional<M02APReconDet> reconDetOpt = reconDetRepository.findByInvoiceno(payable.getVouchernumber());
////        if (!reconDetOpt.isPresent()) {
////            throw new RuntimeException("Invoice details not found for voucher number " + payable.getVouchernumber());
////        }
////        M02APReconDet reconDet = reconDetOpt.get();
////        
////        // Retrieve customer details from m02APRecon using the customer code
////        Optional<M02APRecon> reconOpt = reconRepository.findByCustomerCode(custCode);
////        M02APRecon recon = reconOpt.orElse(null); // Optional: recon may not be mandatory
////        
////        // Combine the results into a DTO for comparison
////        InvoiceComparisonData data = new InvoiceComparisonData();
////        data.setPayable(payable);
////        data.setReconDet(reconDet);
////        data.setRecon(recon);
////        
////        return data;
//    }
    
// // Call ChatGPT API to extract invoice details from the provided text.
//    public List<InvoiceData> massageInvoiceText(String text) {
//        String apiUrl = "https://api.openai.com/v1/chat/completions";
//
//        // Prepare HTTP headers.
//        HttpHeaders headers = new HttpHeaders();
//        headers.setContentType(MediaType.APPLICATION_JSON);
//        headers.setBearerAuth(openaiApiKey);
//
//        // Revised prompt with instruction to remove commas from invoiceAmt.
//        Map<String, Object> requestBody = new HashMap<>();
//        requestBody.put("model", "gpt-4o-mini"); // Use your desired model
//
//        List<Map<String, String>> messages = new ArrayList<>();
//        messages.add(Map.of(
//            "role", "system",
//            "content", "Extract all invoice records from the provided invoice text. " +
//                       "The text consists of two sections. The first section lists invoice records on separate lines, " +
//                       "each containing an invoice date, the literal 'Invoice#' followed by the invoice number, and a PO number. " +
//                       "The second section, appearing after a clear marker like 'Remittance Instructions:', " +
//                       "lists due dates and invoice amounts (one line per invoice). Map each due date and invoice amount (in order) " +
//                       "to the corresponding invoice record from the first section. " +
//                       "For the invoiceAmt field, remove any commas (e.g., convert '11,131.08' to '11131.08'). " +
//                       "Return a JSON array where each element is an object with exactly these keys: " +
//                       "invoiceNo, invoiceDate, invoiceAmt, invoiceDueDate, poNumber, isPaid, isExist, remarks, refCode. " +
//                       "For any missing field, set its value to 'Not specified'. Do not include any extra text or commentary."
//        ));
//        messages.add(Map.of("role", "user", "content", text));
//        requestBody.put("messages", messages);
//
//        HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);
//        RestTemplate restTemplate = new RestTemplate();
//        ResponseEntity<Map> response = restTemplate.postForEntity(apiUrl, request, Map.class);
//
//        List<InvoiceData> invoiceList = new ArrayList<>();
//
//        if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
//            try {
//                // Expected structure: { "choices": [ { "message": { "content": "[{...}, {...}, ...]" } } ], ... }
//                List<?> choices = (List<?>) response.getBody().get("choices");
//                if (choices != null && !choices.isEmpty()) {
//                    Map<?, ?> firstChoice = (Map<?, ?>) choices.get(0);
//                    Map<?, ?> message = (Map<?, ?>) firstChoice.get("message");
//                    if (message != null && message.get("content") != null) {
//                        String jsonContent = message.get("content").toString().trim();
//                        
//                        // Strip Markdown code fences if present
//                        if (jsonContent.startsWith("```")) {
//                            // Remove the starting fence, optionally with language identifier, and the ending fence.
//                            jsonContent = jsonContent.replaceAll("^```(json)?", "").replaceAll("```$", "").trim();
//                        }
//                        
//                        System.out.println("ChatGPT returned JSON: " + jsonContent);
//
//                        // Parse JSON array into a List of Maps.
//                        ObjectMapper mapper = new ObjectMapper();
//                        List<Map<String, String>> resultList = mapper.readValue(
//                                jsonContent, new TypeReference<List<Map<String, String>>>() {});
//
//                        for (Map<String, String> map : resultList) {
//                            InvoiceData data = new InvoiceData();
//                            data.setInvoiceno(map.getOrDefault("invoiceNo", "Not specified"));
//                            data.setInvoicedate(map.getOrDefault("invoiceDate", "Not specified"));
//                            data.setInvoiceamt(map.getOrDefault("invoiceAmt", "Not specified"));
//                            data.setInvoiceduedate(map.getOrDefault("invoiceDueDate", "Not specified"));
//                            data.setPonumber(map.getOrDefault("poNumber", "Not specified"));
//                            data.setIspaid(map.getOrDefault("isPaid", "Not specified"));
//                            data.setIsexist(map.getOrDefault("isExist", "Not specified"));
//                            data.setRemarks(map.getOrDefault("remarks", "Not specified"));
//                            data.setRefcode(map.getOrDefault("refCode", "Not specified"));
//                            invoiceList.add(data);
//                        }
//                        return invoiceList;
//                    }
//                }
//            } catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
//
//        // Return a list with a default invoice if extraction fails.
//        InvoiceData defaultData = new InvoiceData();
//        defaultData.setInvoiceno("Not specified");
//        defaultData.setInvoicedate("Not specified");
//        defaultData.setInvoiceamt("Not specified");
//        defaultData.setInvoiceduedate("Not specified");
//        defaultData.setPonumber("Not specified");
//        defaultData.setIspaid("Not specified");
//        defaultData.setIsexist("Not specified");
//        defaultData.setRemarks("Not specified");
//        defaultData.setRefcode("Not specified");
//        invoiceList.add(defaultData);
//        return invoiceList;
//    }

    public List<InvoiceData> massageInvoiceText(String text) {
        String apiUrl = "https://api.openai.com/v1/chat/completions";

        // Prepare HTTP headers.
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(openaiApiKey);

        // Revised system prompt with instructions for both invoice and credit note extraction.
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", "gpt-4o-mini"); // Use your desired model

        int pdfType = 0;
        if(text.contains("Statement of Account"))
        {
        	pdfType = 1;
        }
        
        List<Map<String, String>> messages = new ArrayList<>();
        if(pdfType == 1) {
        	messages.add(Map.of(
                    "role", "system",
                    "content", "Extract all transaction records from the provided invoice text. " +
                               "There are three document types: " +
                               "1. Invoice – identified by the literal 'Invoice#' or records starting with 'IV'. " +
                               "   The invoice number must include the prefix 'IV'. " +
                               "2. Receipt Note – identified by 'RE' or 'RC'. " +
                               "   The invoice number must include the prefix 'RC'. " +
                               "3. Credit Note – identified by 'CN' or 'Credit Note'. " +
                               "   The invoice number must include the prefix 'CN'. " +
                               "Each record begins with a transaction date in the format DD/MM/YYYY. " +
                               "Only if the date itself (in the format DD/MM/YYYY) is immediately followed by a letter (with no space) should that " +
                               "letter be used as isPaid; if there is any space after the date, isPaid must be 'Not specified'." +
                               "If the transaction date is immediately followed (with no space) by a single letter, then that letter " +
                               "represents the payment status. In that case, set isPaid to that letter (e.g., 'F' for full, 'P' for partial). " +
                               "If the transaction date is not immediately followed by a letter, set isPaid to 'Not specified'. " +
                               "Also extract the following fields: " +
                               "invoiceNo (including its prefix), invoiceDate (the transaction date without the appended letter), " +
                               "invoiceAmt (the amount with any commas removed), invoiceDueDate, poNumber, isExist, remarks, and refCode. " +
                               "For any missing field, use 'Not specified'. " +
                               "Return a JSON array where each element is an object with exactly these keys: " +
                               "type, invoiceNo, invoiceDate, invoiceAmt, invoiceDueDate, poNumber, isPaid, isExist, remarks, refCode. " +
                               "Do not include any extra text or commentary."
                ));

        } else {
          messages.add(Map.of(
          "role", "system",
          "content", "Extract all invoice records from the provided invoice text. " +
                     "The text consists of two sections. The first section lists invoice records on separate lines, " +
                     "each containing an invoice date, the literal 'Invoice#' followed by the invoice number, and a PO number. " +
                     "The second section, appearing after a clear marker like 'Remittance Instructions:', " +
                     "lists due dates and invoice amounts (one line per invoice). Map each due date and invoice amount (in order) " +
                     "to the corresponding invoice record from the first section. " +
                     "For the invoiceAmt field, remove any commas (e.g., convert '11,131.08' to '11131.08'). " +
                     "Return a JSON array where each element is an object with exactly these keys: " +
                     "type, invoiceNo, invoiceDate, invoiceAmt, invoiceDueDate, poNumber, isPaid, isExist, remarks, refCode. " +
                     "Set type as 'Invoice'."+
                     "For any missing field, set its value to 'Not specified'. Do not include any extra text or commentary."
        		  ));
        }
        
        messages.add(Map.of("role", "user", "content", text));
        requestBody.put("messages", messages);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Map> response = restTemplate.postForEntity(apiUrl, request, Map.class);

        List<InvoiceData> invoiceList = new ArrayList<>();

        if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
            try {
                // Expected structure: { "choices": [ { "message": { "content": "[{...}, {...}, ...]" } } ], ... }
                List<?> choices = (List<?>) response.getBody().get("choices");
                if (choices != null && !choices.isEmpty()) {
                    Map<?, ?> firstChoice = (Map<?, ?>) choices.get(0);
                    Map<?, ?> message = (Map<?, ?>) firstChoice.get("message");
                    if (message != null && message.get("content") != null) {
                        String jsonContent = message.get("content").toString().trim();
                        // Remove any Markdown code fences if present.
                        if (jsonContent.startsWith("```")) {
                            jsonContent = jsonContent.replaceAll("^```(json)?", "").replaceAll("```$", "").trim();
                        }
                        System.out.println("ChatGPT returned JSON: " + jsonContent);

                        ObjectMapper mapper = new ObjectMapper();
                        List<Map<String, String>> resultList = mapper.readValue(
                                jsonContent, new TypeReference<List<Map<String, String>>>() {});

                        for (Map<String, String> map : resultList) {
                            InvoiceData data = new InvoiceData();
                            data.setType(map.getOrDefault("type", "Not specified"));
                            data.setInvoiceno(map.getOrDefault("invoiceNo", "Not specified"));
                            data.setInvoicedate(map.getOrDefault("invoiceDate", "Not specified"));
                            data.setInvoiceamt(map.getOrDefault("invoiceAmt", "Not specified"));
                            data.setInvoiceduedate(map.getOrDefault("invoiceDueDate", "Not specified"));
                            data.setPonumber(map.getOrDefault("poNumber", "Not specified"));
                            data.setIspaid(map.getOrDefault("isPaid", "Not specified"));
                            data.setIsexist(map.getOrDefault("isExist", "Not specified"));
                            data.setRemarks(map.getOrDefault("remarks", "Not specified"));
                            data.setRefcode(map.getOrDefault("refCode", "Not specified"));
                            invoiceList.add(data);
                        }
                        return invoiceList;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        // If extraction fails, return a list with a default InvoiceData.
        InvoiceData defaultData = new InvoiceData();
        defaultData.setType("Not specified");
        defaultData.setInvoiceno("Not specified");
        defaultData.setInvoicedate("Not specified");
        defaultData.setInvoiceamt("Not specified");
        defaultData.setInvoiceduedate("Not specified");
        defaultData.setPonumber("Not specified");
        defaultData.setIspaid("Not specified");
        defaultData.setIsexist("Not specified");
        defaultData.setRemarks("Not specified");
        defaultData.setRefcode("Not specified");
        invoiceList.add(defaultData);
        return invoiceList;
    }
}
