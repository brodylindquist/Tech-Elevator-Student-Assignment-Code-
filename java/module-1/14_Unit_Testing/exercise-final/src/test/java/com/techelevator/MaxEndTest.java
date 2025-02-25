package com.techelevator;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class MaxEndTest {

    @Test
    public void endLargerTest() {
        // Arrange
        MaxEnd3 exercises = new MaxEnd3();

        assertArrayEquals(new int[] { 3, 3, 3 }, exercises.makeArray(new int[] { 1, 0, 3 }));
        assertArrayEquals(new int[] { 3, 3, 3 }, exercises.makeArray(new int[] { 1, 10, 3 }));
    }

    @Test
    public void beginningLargerTest() {
        // Arrange
        MaxEnd3 exercises = new MaxEnd3();

        // Assert
        assertArrayEquals(new int[] { 13, 13, 13 }, exercises.makeArray(new int[] { 13, 0, 3 }));
        assertArrayEquals(new int[] { 13, 13, 13 }, exercises.makeArray(new int[] { 13, 20, 3 }));

    }

    @Test
    public void endSameSizesTest() {
        // Arrange
        MaxEnd3 exercises = new MaxEnd3();

        // Assert
        assertArrayEquals(new int[] { 10, 10, 10 }, exercises.makeArray(new int[] { 10, 0, 10 }));
        assertArrayEquals(new int[] { 10, 10, 10 }, exercises.makeArray(new int[] { 10, 20, 10 }));
    }

}
