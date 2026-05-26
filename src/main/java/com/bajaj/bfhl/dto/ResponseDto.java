package com.bajaj.bfhl.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class ResponseDto {

    @JsonProperty("is_success")
    private boolean isSuccess;

    @JsonProperty("user_id")
    private String userId;

    private String email;

    @JsonProperty("roll_number")
    private String rollNumber;

    @JsonProperty("odd_numbers")
    private List<String> oddNumbers;

    @JsonProperty("even_numbers")
    private List<String> evenNumbers;

    private List<String> alphabets;

    @JsonProperty("special_characters")
    private List<String> specialCharacters;

    private String sum;

    @JsonProperty("concat_string")
    private String concatString;

    // --- getters & setters ---

    @JsonProperty("is_success")
    public boolean isSuccess() {
        return isSuccess;
    }

    @JsonProperty("is_success")
    public void setSuccess(boolean success) {
        isSuccess = success;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public void setRollNumber(String rollNumber) {
        this.rollNumber = rollNumber;
    }

    public List<String> getOddNumbers() {
        return oddNumbers;
    }

    public void setOddNumbers(List<String> oddNumbers) {
        this.oddNumbers = oddNumbers;
    }

    public List<String> getEvenNumbers() {
        return evenNumbers;
    }

    public void setEvenNumbers(List<String> evenNumbers) {
        this.evenNumbers = evenNumbers;
    }

    public List<String> getAlphabets() {
        return alphabets;
    }

    public void setAlphabets(List<String> alphabets) {
        this.alphabets = alphabets;
    }

    public List<String> getSpecialCharacters() {
        return specialCharacters;
    }

    public void setSpecialCharacters(List<String> specialCharacters) {
        this.specialCharacters = specialCharacters;
    }

    public String getSum() {
        return sum;
    }

    public void setSum(String sum) {
        this.sum = sum;
    }

    public String getConcatString() {
        return concatString;
    }

    public void setConcatString(String concatString) {
        this.concatString = concatString;
    }

    // --- static builder ---

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private final ResponseDto dto = new ResponseDto();

        public Builder isSuccess(boolean val) { dto.isSuccess = val; return this; }
        public Builder userId(String val) { dto.userId = val; return this; }
        public Builder email(String val) { dto.email = val; return this; }
        public Builder rollNumber(String val) { dto.rollNumber = val; return this; }
        public Builder oddNumbers(List<String> val) { dto.oddNumbers = val; return this; }
        public Builder evenNumbers(List<String> val) { dto.evenNumbers = val; return this; }
        public Builder alphabets(List<String> val) { dto.alphabets = val; return this; }
        public Builder specialCharacters(List<String> val) { dto.specialCharacters = val; return this; }
        public Builder sum(String val) { dto.sum = val; return this; }
        public Builder concatString(String val) { dto.concatString = val; return this; }

        public ResponseDto build() {
            return dto;
        }
    }
}
