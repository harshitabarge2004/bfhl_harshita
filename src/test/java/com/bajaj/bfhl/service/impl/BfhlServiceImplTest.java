package com.bajaj.bfhl.service.impl;

import com.bajaj.bfhl.dto.RequestDto;
import com.bajaj.bfhl.dto.ResponseDto;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BfhlServiceImplTest {

    private BfhlServiceImpl service;

    @BeforeEach
    void setUp() {
        service = new BfhlServiceImpl();
    }

    // ---- Example A ----
    @Test
    @DisplayName("Example A: mixed input with letters, numbers, and special chars")
    void testExampleA() {
        RequestDto request = new RequestDto();
        request.setData(Arrays.asList("a", "1", "334", "4", "R", "$"));

        ResponseDto response = service.processData(request);

        assertTrue(response.isSuccess());
        assertEquals("harshita_barge_27082004", response.getUserId());
        assertEquals("harshitabarge231181@acropolis.in", response.getEmail());
        assertEquals("0827AL231053", response.getRollNumber());

        assertEquals(List.of("1"), response.getOddNumbers());
        assertEquals(List.of("334", "4"), response.getEvenNumbers());
        assertEquals(List.of("A", "R"), response.getAlphabets());
        assertEquals(List.of("$"), response.getSpecialCharacters());
        assertEquals("339", response.getSum());
        assertEquals("Ra", response.getConcatString());
    }

    // ---- Example B ----
    @Test
    @DisplayName("Example B: multiple alphabets, numbers, and special chars")
    void testExampleB() {
        RequestDto request = new RequestDto();
        request.setData(Arrays.asList("2", "a", "y", "4", "&", "-", "*", "5", "92", "b"));

        ResponseDto response = service.processData(request);

        assertTrue(response.isSuccess());
        assertEquals(List.of("5"), response.getOddNumbers());
        assertEquals(List.of("2", "4", "92"), response.getEvenNumbers());
        assertEquals(List.of("A", "Y", "B"), response.getAlphabets());
        assertEquals(List.of("&", "-", "*"), response.getSpecialCharacters());
        assertEquals("103", response.getSum());
        assertEquals("ByA", response.getConcatString());
    }

    // ---- Example C ----
    @Test
    @DisplayName("Example C: multi-character alphabet items")
    void testExampleC() {
        RequestDto request = new RequestDto();
        request.setData(Arrays.asList("A", "ABCD", "DOE"));

        ResponseDto response = service.processData(request);

        assertTrue(response.isSuccess());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertEquals(List.of("A", "ABCD", "DOE"), response.getAlphabets());
        assertTrue(response.getSpecialCharacters().isEmpty());
        assertEquals("0", response.getSum());
        assertEquals("EoDdCbAa", response.getConcatString());
    }

    // ---- Edge cases ----
    @Test
    @DisplayName("Only numbers — no alphabets or specials")
    void testOnlyNumbers() {
        RequestDto request = new RequestDto();
        request.setData(Arrays.asList("10", "3", "7"));

        ResponseDto response = service.processData(request);

        assertTrue(response.isSuccess());
        assertEquals(List.of("3", "7"), response.getOddNumbers());
        assertEquals(List.of("10"), response.getEvenNumbers());
        assertTrue(response.getAlphabets().isEmpty());
        assertEquals("20", response.getSum());
        assertEquals("", response.getConcatString());
    }

    @Test
    @DisplayName("Only alphabets — no numbers or specials")
    void testOnlyAlphabets() {
        RequestDto request = new RequestDto();
        request.setData(Arrays.asList("x", "Y", "z"));

        ResponseDto response = service.processData(request);

        assertTrue(response.isSuccess());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertEquals(List.of("X", "Y", "Z"), response.getAlphabets());
        assertEquals("0", response.getSum());
        assertEquals("ZyX", response.getConcatString());
    }

    @Test
    @DisplayName("Empty data list returns defaults")
    void testEmptyDataList() {
        RequestDto request = new RequestDto();
        request.setData(Collections.emptyList());

        ResponseDto response = service.processData(request);

        assertTrue(response.isSuccess());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertTrue(response.getAlphabets().isEmpty());
        assertTrue(response.getSpecialCharacters().isEmpty());
        assertEquals("0", response.getSum());
        assertEquals("", response.getConcatString());
    }

    @Test
    @DisplayName("Only special characters")
    void testOnlySpecialCharacters() {
        RequestDto request = new RequestDto();
        request.setData(Arrays.asList("@", "#", "!"));

        ResponseDto response = service.processData(request);

        assertTrue(response.isSuccess());
        assertTrue(response.getOddNumbers().isEmpty());
        assertTrue(response.getEvenNumbers().isEmpty());
        assertTrue(response.getAlphabets().isEmpty());
        assertEquals(List.of("@", "#", "!"), response.getSpecialCharacters());
        assertEquals("0", response.getSum());
        assertEquals("", response.getConcatString());
    }
}
