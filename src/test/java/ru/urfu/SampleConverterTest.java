package ru.urfu;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SampleConverterTest {

    private final SampleConverter converter = new SampleConverter();

    @Test
    void testConvertWithValidUserMessage() {
        String userMessage = "Васап пипл";
        String expectedOutput = "Ваше сообщение: 'Васап пипл'";

        String convertMethodOutput = converter.convert(userMessage);

        assertEquals(expectedOutput, convertMethodOutput);
    }

    @Test
    void testConvertWithBlankUserMessage() {
        String userMessage = "";
        boolean result = converter.isMessageValid(userMessage);

        assertFalse(result);
    }

    @Test
    void testConvertWithNullUserMessage() {
        boolean result = converter.isMessageValid(null);

        assertFalse(result);
    }
}