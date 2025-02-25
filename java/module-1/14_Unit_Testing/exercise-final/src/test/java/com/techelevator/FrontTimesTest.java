package com.techelevator;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.assertEquals;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class FrontTimesTest {

    @Test
    public void stringGreaterThan3Tests() {
        // Arrange
        FrontTimes exercise = new FrontTimes();

        // Assert
        assertEquals("JosJosJos", exercise.generateString("Josh", 3));
        assertEquals("JosJos", exercise.generateString("Josh", 2));
        assertEquals("Jos", exercise.generateString("Josh", 1));
    }

    @Test
    public void stringLessThan3Tests() {
        // Arrange
        FrontTimes exercise = new FrontTimes();

        // Assert
        assertEquals("JoJoJo", exercise.generateString("Jo", 3));
        assertEquals("JoJo", exercise.generateString("Jo", 2));
        assertEquals("Jo", exercise.generateString("Jo", 1));
    }

    @Test
    public void emptyStringTests() {
        // Arrange
        FrontTimes exercise = new FrontTimes();

        // Assert
        assertEquals("", exercise.generateString("", 3));
        assertEquals("", exercise.generateString("", 2));
        assertEquals("", exercise.generateString("", 1));
    }

    @Test
    public void nullTests() {
        // Arrange
        FrontTimes exercise = new FrontTimes();

        // Assert
        assertEquals("", exercise.generateString(null, 3));
        assertEquals("", exercise.generateString(null, 2));
        assertEquals("", exercise.generateString(null, 1));
    }

}
