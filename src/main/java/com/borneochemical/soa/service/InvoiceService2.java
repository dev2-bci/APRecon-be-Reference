package com.borneochemical.soa.service;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.borneochemical.soa.model.Invoice;
import com.borneochemical.soa.repository.InvoiceRepository;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpEntity;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.ResponseEntity;

import org.springframework.http.MediaType;

import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

import java.io.IOException;

@Service
public class InvoiceService2 {

	@Value("${openai.api.key}")
    private String openaiApiKey;
    
    @Autowired
    private InvoiceRepository invoiceRepository;

    public String extractTextFromPdf(MultipartFile file) {
    	 try (PDDocument document = PDDocument.load(file.getInputStream())) {
             PDFTextStripper stripper = new PDFTextStripper();
             return stripper.getText(document);
         } catch (IOException e) {
             e.printStackTrace();
             return "Error extracting text";
         }
        // PDF extraction logic (as shown above)
    }

    public boolean compareInvoiceData(String extractedText) {
        // Example: extract an invoice number from the text (using regex or another method)
        String invoiceNumberFromPdf = extractInvoiceNumber(extractedText);

        // Retrieve invoice details from the database
        Invoice invoiceFromDb = invoiceRepository.findByInvoiceNumber(invoiceNumberFromPdf);

        if (invoiceFromDb == null) {
            return false; // Invoice not found in the database
        }
        
        System.out.println("Invoice Number From PDF "+extractedText);
        System.out.println("Invoice Number From DB "+invoiceFromDb.getInvoiceNumber());
      //  System.out.println("Invoice Number From PDF "+invoiceNumberFromPdf);

        // Add your custom comparison logic here
        // For instance, you might compare amounts, dates, etc.
        return true; // Return true if invoice data matches, false otherwise
    }

    // Call ChatGPT API to massage the extracted text and retrieve the invoice number
    public String massageInvoiceText(String text) {
        String apiUrl = "https://api.openai.com/v1/chat/completions";

        // Prepare HTTP headers
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(openaiApiKey);

        // Prepare the ChatGPT request payload. Here we instruct ChatGPT to extract the invoice number.
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", "gpt-4o-mini");

        List<Map<String, String>> messages = new ArrayList<>();
        messages.add(Map.of("role", "system", "content", "Extract the invoice number from the provided invoice text. Return only the invoice number."));
        messages.add(Map.of("role", "user", "content", text));

        requestBody.put("messages", messages);

        HttpEntity<Map<String, Object>> request = new HttpEntity<>(requestBody, headers);

        // Use RestTemplate to send the POST request
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Map> response = restTemplate.postForEntity(apiUrl, request, Map.class);

        if (response.getStatusCode() == HttpStatus.OK && response.getBody() != null) {
            // The response body will have a structure like:
            // { "choices": [ { "message": { "content": "INV-001" } } ], ... }
            try {
                List choices = (List) response.getBody().get("choices");
                if (choices != null && !choices.isEmpty()) {
                    Map firstChoice = (Map) choices.get(0);
                    Map message = (Map) firstChoice.get("message");
                    if (message != null && message.get("content") != null) {
                        return message.get("content").toString().trim();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return "Invoice number not found";
    }

    // Modify your method to use ChatGPT API for invoice number extraction
    public String extractInvoiceNumber(String text) {
        // Instead of a dummy return, call the ChatGPT API to massage the text
        return massageInvoiceText(text);
    }
}

