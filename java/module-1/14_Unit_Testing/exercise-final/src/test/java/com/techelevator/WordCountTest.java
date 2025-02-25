package com.techelevator;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;

@TestMethodOrder(MethodOrderer.MethodName.class)
public class WordCountTest {

    @Test
    public void null_ExpectEmptySet() {
        // Arrange
        WordCount exercises = new WordCount();

        // Assert
        assertEquals(new HashMap<String, Integer>(), exercises.getCount(null));
    }

    @Test
    public void emptySetTest_ExpectEmptySet() {
        // Arrange
        WordCount exercises = new WordCount();

        // Assert
        assertEquals(new HashMap<String, Integer>(), exercises.getCount(new String[] {}));
    }

    @Test
    public void uniqueTest_Expect1Each() {
        // Arrange
        WordCount exercises = new WordCount();

        Map<String, Integer> expected = new HashMap<>();
        expected.put("Josh", 1);
        expected.put("David", 1);
        expected.put("Casey", 1);
        expected.put("Craig", 1);

        // Assert
        assertEquals(expected, exercises.getCount(new String[] { "Josh", "David", "Casey", "Craig" }));
    }

    @Test
    public void repeatingTest() {
        // Arrange
        WordCount exercises = new WordCount();

        Map<String, Integer> expected = new HashMap<>();
        expected.put("Josh", 4);

        // Assert
        assertEquals(expected, exercises.getCount(new String[] { "Josh", "Josh", "Josh", "Josh" }));
    }

    @Test
    public void wordNotProvidedTests() {
        // Arrange
        WordCount exercises = new WordCount();

        Map<String, Integer> expected = new HashMap<>();
        expected.put("Josh", 4);

        // Assert
        assertNotEquals(expected, exercises.getCount(new String[] { "Craig", "Craig", "Craig", "Craig" }));
    }
}
