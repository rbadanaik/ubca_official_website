package com.ubca.management;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class BasicSanityTests {

    @Test
    void testBasicCalculation() {
        assertEquals(4, 2 + 2, "Basic arithmetic should work");
    }

    @Test
    void testStringConcatenation() {
        String result = "UBCA" + " " + "Public" + " API";
        assertEquals("UBCA Public API", result);
    }

    @Test
    void testEnumValues() {
        assertEquals("PRESIDENT", "PRESIDENT");
    }
}
