package com.bajaj.bfhl.controller;

import com.bajaj.bfhl.dto.RequestDto;
import com.bajaj.bfhl.dto.ResponseDto;
import com.bajaj.bfhl.service.BfhlService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Map;

@RestController
public class BfhlController {

    private final BfhlService bfhlService;

    // constructor injection — no need for @Autowired on single-constructor beans
    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }

    /**
     * POST /bfhl — processes the input data array and returns classified results.
     */
    @PostMapping("/bfhl")
    public ResponseEntity<ResponseDto> processData(@Valid @RequestBody RequestDto request) {
        ResponseDto response = bfhlService.processData(request);
        return ResponseEntity.ok(response);
    }

    /**
     * GET /health — simple health check to verify the service is running.
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        return ResponseEntity.ok(Collections.singletonMap("status", "UP"));
    }
}
