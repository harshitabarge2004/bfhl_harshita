package com.bajaj.bfhl.service.impl;

import com.bajaj.bfhl.dto.RequestDto;
import com.bajaj.bfhl.dto.ResponseDto;
import com.bajaj.bfhl.service.BfhlService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class BfhlServiceImpl implements BfhlService {

    private static final String USER_ID = "harshita_barge_27082004";
    private static final String EMAIL = "harshitabarge231181@acropolis.in";
    private static final String ROLL_NUMBER = "0827AL231053";

    @Override
    public ResponseDto processData(RequestDto request) {
        List<String> data = request.getData();

        List<String> oddNumbers = new ArrayList<>();
        List<String> evenNumbers = new ArrayList<>();
        List<String> alphabets = new ArrayList<>();
        List<String> specialCharacters = new ArrayList<>();
        long totalSum = 0;

        for (String item : data) {
            if (isNumeric(item)) {
                // parse the number and classify odd/even
                long num = Long.parseLong(item);
                totalSum += num;

                if (num % 2 == 0) {
                    evenNumbers.add(item);
                } else {
                    oddNumbers.add(item);
                }
            } else if (isAlpha(item)) {
                // purely alphabetical — store in UPPERCASE
                alphabets.add(item.toUpperCase());
            } else {
                // everything else is a special character
                specialCharacters.add(item);
            }
        }

        String concatString = buildConcatString(alphabets);

        return ResponseDto.builder()
                .isSuccess(true)
                .userId(USER_ID)
                .email(EMAIL)
                .rollNumber(ROLL_NUMBER)
                .oddNumbers(oddNumbers)
                .evenNumbers(evenNumbers)
                .alphabets(alphabets)
                .specialCharacters(specialCharacters)
                .sum(String.valueOf(totalSum))
                .concatString(concatString)
                .build();
    }

    /**
     * Checks if a string represents a valid integer (handles negatives too).
     */
    private boolean isNumeric(String s) {
        if (s == null || s.isEmpty()) return false;
        try {
            Long.parseLong(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Checks if every character in the string is a letter (A-Z, a-z).
     */
    private boolean isAlpha(String s) {
        if (s == null || s.isEmpty()) return false;
        for (char c : s.toCharArray()) {
            if (!Character.isLetter(c)) return false;
        }
        return true;
    }

    /**
     * 1. Collect every individual letter from all alphabet items
     * 2. Reverse the full letter sequence
     * 3. Apply alternating caps: index 0 = uppercase, 1 = lowercase, 2 = uppercase ...
     */
    private String buildConcatString(List<String> alphabets) {
        // step 1: gather all individual letters
        List<Character> letters = new ArrayList<>();
        for (String alpha : alphabets) {
            for (char c : alpha.toCharArray()) {
                letters.add(c);
            }
        }

        if (letters.isEmpty()) return "";

        // step 2: reverse
        Collections.reverse(letters);

        // step 3: alternating caps
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < letters.size(); i++) {
            char ch = letters.get(i);
            if (i % 2 == 0) {
                sb.append(Character.toUpperCase(ch));
            } else {
                sb.append(Character.toLowerCase(ch));
            }
        }

        return sb.toString();
    }
}
