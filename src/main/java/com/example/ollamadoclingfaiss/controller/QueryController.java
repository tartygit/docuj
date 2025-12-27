package com.example.ollamadoclingfaiss.controller;

import com.example.ollamadoclingfaiss.model.QueryRequest;
import com.example.ollamadoclingfaiss.service.OllamaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
public class QueryController {

    private final OllamaService ollamaService;

    public QueryController(OllamaService ollamaService) {
        this.ollamaService = ollamaService;
    }

    @PostMapping("/search")
    public ResponseEntity<List<String>> search(@RequestBody QueryRequest queryRequest) {
        return ResponseEntity.status(501).body(List.of("Not Implemented"));
    }

    @PostMapping("/query")
    public Flux<String> query(@RequestBody QueryRequest queryRequest) {
        // List<Document> context = faissService.search(queryRequest.getQuery());
        // String contextText = context.stream()
        //         .map(Document::getContent)
        //         .collect(Collectors.joining("\n"));
        return ollamaService.generateResponse(queryRequest.getQuery(), "This is a placeholder context.");
    }
}
