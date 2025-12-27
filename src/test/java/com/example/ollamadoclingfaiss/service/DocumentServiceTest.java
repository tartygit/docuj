package com.example.ollamadoclingfaiss.service;

import org.junit.jupiter.api.Test;
import org.springframework.core.io.ClassPathResource;
import org.springframework.mock.web.MockMultipartFile;

import java.io.IOException;
import java.io.InputStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DocumentServiceTest {

    @Test
    void extractTextFromTxt() throws IOException {
        DocumentService documentService = new DocumentService();
        MockMultipartFile file = new MockMultipartFile("file", "test.txt", "text/plain", "This is a test".getBytes());
        String text = documentService.extractText(file);
        assertEquals("This is a test", text.trim());
    }

    @Test
    void extractTextFromPdf() throws IOException {
        DocumentService documentService = new DocumentService();
        InputStream inputStream = new ClassPathResource("test.pdf").getInputStream();
        MockMultipartFile file = new MockMultipartFile("file", "test.pdf", "application/pdf", inputStream);
        String text = documentService.extractText(file);
        assertEquals("This is a test PDF file.", text.trim());
    }

    @Test
    void extractTextFromDocx() throws IOException {
        DocumentService documentService = new DocumentService();
        InputStream inputStream = new ClassPathResource("test.docx").getInputStream();
        MockMultipartFile file = new MockMultipartFile("file", "test.docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", inputStream);
        String text = documentService.extractText(file);
        assertEquals("This is a test DOCX file.", text.trim());
    }
}
