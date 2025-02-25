package com.techelevator;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class NonStartTest {

    @Test
    public void fullStrings_ExpectNormalConcatenation() {
        // Arrange
        NonStart exercises = new NonStart();

        // Assert
        assertEquals("ihere", exercises.getPartialString("Hi", "There"));
    }

    @Test
    public void partialStrings_ExpectPartialConcatenation() {
        // Arrange
        NonStart exercises = new NonStart();

        // Assert
        assertEquals("here", exercises.getPartialString("", "There"));
        assertEquals("i", exercises.getPartialString("Hi", ""));
        assertEquals("here", exercises.getPartialString(null, "There"));
        assertEquals("i", exercises.getPartialString("Hi", null));
    }

}
