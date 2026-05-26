package com.bajaj.bfhl.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public class RequestDto {

    @JsonProperty("data")
    @NotNull(message = "data field must not be null")
    private List<String> data;

    public RequestDto() {
    }

    public RequestDto(List<String> data) {
        this.data = data;
    }

    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }
}
