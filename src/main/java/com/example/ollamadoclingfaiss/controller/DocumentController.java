package com.example.ollamadoclingfaiss.controller;

import com.example.ollamadoclingfaiss.service.DocumentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadDocument(@RequestParam("file") MultipartFile file) {
        try {
            String text = documentService.extractText(file);
            // faissService.storeEmbeddings(text, Map.of("filename", file.getOriginalFilename()));
            return ResponseEntity.ok("Document uploaded and processed successfully.");
        } catch (IOException e) {
            return ResponseEntity.status(500).body("Failed to process document: " + e.getMessage());
        }
    }
}
