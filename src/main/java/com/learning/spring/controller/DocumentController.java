package com.learning.spring.controller;


import com.learning.spring.entity.PersonDocument;
import com.learning.spring.service.DocumentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/document")
public class DocumentController {


    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @PostMapping("/{personId}")
    public ResponseEntity<String> createDocument(
            @PathVariable Long personId,
            @RequestBody List<PersonDocument> personDocumentList){

        return  ResponseEntity.ok(documentService
                .createDocumentsByPersonId(personId,personDocumentList));

    }
}
