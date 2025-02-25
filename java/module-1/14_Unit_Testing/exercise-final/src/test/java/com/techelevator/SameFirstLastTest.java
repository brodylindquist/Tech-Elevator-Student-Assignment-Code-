package com.techelevator;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class SameFirstLastTest {

    @Test
    public void null_ExpectFalse() {
        // Arrange
        SameFirstLast exercises = new SameFirstLast();

        // Assert
		assertFalse(exercises.isItTheSame(null));
    }

    @Test
    public void arrayLength0_ExpectFalse() {
        // Arrange
        SameFirstLast exercises = new SameFirstLast();

        // Assert
		assertFalse(exercises.isItTheSame(new int[] {}));
    }

    @Test
    public void arrayLength1_ExpectTrue() {
        // Arrange
        SameFirstLast exercises = new SameFirstLast();

        // Assert
		assertTrue(exercises.isItTheSame(new int[] { 1 }));
    }

    @Test
    public void arrayLength2OrMore() {
        // Arrange
        SameFirstLast exercises = new SameFirstLast();

        // Assert
		assertTrue(exercises.isItTheSame(new int[] { 1, 1 }));
		assertTrue(exercises.isItTheSame(new int[] { 1, 3, 1 }));
		assertFalse(exercises.isItTheSame(new int[] { 1, 3 }));
		assertFalse(exercises.isItTheSame(new int[] { 1, 3, 3 }));

    }

}
