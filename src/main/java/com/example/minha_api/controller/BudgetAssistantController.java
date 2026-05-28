package com.example.minha_api.controller;

import com.example.minha_api.dto.AssistantResponse;
import com.example.minha_api.service.BudgetAssistantService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/assistant")
public class BudgetAssistantController {

    private final BudgetAssistantService service;

    public BudgetAssistantController(
            BudgetAssistantService service
    ) {

        this.service =
                service;
    }

    @PostMapping("/audio")
    public ResponseEntity<AssistantResponse>
    uploadAudio(

            @RequestParam(
                    "file"
            )
            MultipartFile file
    ) {

        return ResponseEntity.ok(
                service.process(file)
        );
    }

}