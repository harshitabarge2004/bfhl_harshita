package com.bajaj.bfhl.service;

import com.bajaj.bfhl.dto.RequestDto;
import com.bajaj.bfhl.dto.ResponseDto;

public interface BfhlService {

    /**
     * Processes the input data array and returns classified results.
     */
    ResponseDto processData(RequestDto request);
}
